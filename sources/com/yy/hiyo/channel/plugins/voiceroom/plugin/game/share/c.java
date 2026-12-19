package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share;

import android.graphics.Bitmap;
import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.q;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.hiyo.share.base.dataprovider.ShareDataProvider;
import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public class c extends ShareDataProvider {
    private View g;

    public c() {
    }

    public static /* synthetic */ void O(c r0, com.yy.hiyo.share.base.dataprovider.a r1) {
        r0.P(r1);
    }

    private /* synthetic */ void P(com.yy.hiyo.share.base.dataprovider.a r9) {
        View r0 = this.g;
        if (r0 != null) goto L13;
        r9.a(null);
        m.d("ImageShareDataProvider", "imageGenView = null", new Object[0]);
        return;
    L13:
        Bitmap r1 = q.d(r0, Bitmap.Config.RGB_565);     // Catch: Exception -> L10
        String r4 = ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).WC();     // Catch: Exception -> L10
        String r6 = r4 + File.separator + "voice_room_game_share_image.jpg";     // Catch: Exception -> L10
        if (w1.l0(r6) == false) goto L8;
        w1.x0(r6);     // Catch: Exception -> L10
    L8:
        r9.a(q.h(r1, "voice_room_game_share_image.jpg", r4, Bitmap.CompressFormat.JPEG));     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        m.d("ImageShareDataProvider", "build image error, " + e.getMessage(), new Object[0]);
        r9.a(null);
    }

    public void Q(View r1) {
        this.g = r1;
        M();
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void u(final com.yy.hiyo.share.base.dataprovider.a<String> r2) {
        u.q(new b(this, r2));
    }
}
