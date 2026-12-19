package com.yy.im.module.room.holder;

import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes9.dex */
public class BaseEmojiHolder extends ChatBaseHolder {
    protected SVGAImageView svBigFace;

    class a implements com.yy.hiyo.channel.base.callback.bigface.b {
        final /* synthetic */ String a;
        final /* synthetic */ BaseEmojiHolder b;

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.BaseEmojiHolder$a$a, reason: collision with other inner class name */
        class C2567a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ a a;

            C2567a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(Exception r4) {
                com.yy.base.logger.m.d("BaseEmojiHolder", "getResPath path is empty id: %s", new Object[]{this.a.a});
                this.a.b.svBigFace.J(true);
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(com.opensource.svgaplayer.z r1) {
                this.a.b.svBigFace.A();
            }
        }

        a(BaseEmojiHolder r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.callback.bigface.b
        public void b(HashMap<String, String> r4) {
            String r5 = r4.get(this.a + ".svga");
            if (TextUtils.isEmpty(r5) == true) goto L5;
            com.yy.framework.core.ui.svga.i.l(this.b.svBigFace, r5, new C2567a(this));
            return;
        L5:
            com.yy.base.logger.m.d("BaseEmojiHolder", "getResPath path is empty id: %s", new Object[]{this.a});
            this.b.svBigFace.J(true);
        }

        @Override // com.yy.hiyo.channel.base.callback.bigface.b
        public void onError(int r3, String r4) {
            com.yy.base.logger.m.d("BaseEmojiHolder", "getResPath errorType: %d, errorInfo: %s", new Object[]{Integer.valueOf(r3), r4});
            this.b.svBigFace.J(true);
        }
    }

    BaseEmojiHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.svBigFace = (SVGAImageView) r1.findViewById(R.id.sv_c_msg);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r4) {
        super.setData(r4);
        String r0 = r4.a.getContent();
        this.svBigFace.setTag(R.id.chat_message_data, r4);
        ((com.yy.hiyo.channel.base.service.e) getServiceManager().U(com.yy.hiyo.channel.base.service.e.class)).zk(r0, new a(this, r0));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
