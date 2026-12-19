package com.yy.hiyo.channel.module.roomrecordpage.historyrecord.model;

import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import biz.PluginInfo;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.mvp.base.h;
import java.util.Collections;
import java.util.List;
import net.ihago.channel.srv.mgr.HistoryChannel;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    private t<List<Object>> a;
    private final f b;
    private final h c;
    private com.yy.framework.core.ui.dialog.frame.h d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.roomrecordpage.historyrecord.model.a$a, reason: collision with other inner class name */
    class C1529a implements h0 {
        final /* synthetic */ a a;

        C1529a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            RoomTrack.INSTANCE.onVoiceRoomHistoryListDeleteCancel();
            com.yy.base.featurelog.d.b("FTVoiceRoom", "VoiceRoomHistoryModeldelete cancel", new Object[0]);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            RoomTrack.INSTANCE.onVoiceRoomHistoryListDeleteSure();
            com.yy.base.featurelog.d.b("FTVoiceRoom", "VoiceRoomHistoryModeldelete ok", new Object[0]);
            a.a(this.a).i();
            a.b(this.a).q(Collections.emptyList());
        }
    }

    class b implements com.yy.appbase.common.e<List<Object>> {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        public void a(List<Object> r2) {
            if (a.b(this.a) != null) goto L5;
            return;
        L5:
            a.b(this.a).q(r2);
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(List<Object> r1) {
            a(r1);
        }
    }

    public a(h r2) {
        this.c = r2;
        this.b = new f(ServiceManagerProxy.d());
    }

    static /* synthetic */ f a(a r0) {
        return r0.b;
    }

    static /* synthetic */ t b(a r0) {
        return r0.a;
    }

    private FragmentActivity d() {
        return (FragmentActivity) this.c.getContext();
    }

    public void c(String r5, int r6) {
        EnterParam r7 = EnterParam.obtain(r5, 9, "");
        r7.entryInfo = new EntryInfo(FirstEntType.ME_PAGE, "1", "2");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r7;
        r7.setExtra("pluginType", Integer.valueOf(r6));
        v.r().v(r0);
    }

    public LiveData<List<Object>> e() {
        if (this.a != null) goto L6;
        this.a = new t();
    L6:
        return this.a;
    }

    public void f(HistoryChannel r2) {
        if (r2 == null) goto L6;
        PluginInfo r0 = r2.plugin_info;
        if (r0 == null) goto L6;
        String r3 = r2.cid;
        int r1 = r0.type.intValue();
    L7:
        c(r3, r1);
        return;
    L6:
        r3 = r2.cid;
        r1 = -1;
        goto L7
    }

    public void g() {
        this.b.l(new b(this));
    }

    public void h() {
        com.yy.base.featurelog.d.b("FTVoiceRoom", "VoiceRoomHistoryModelshow delete dialog", new Object[0]);
        RoomTrack r0 = RoomTrack.INSTANCE;
        r0.onVoiceRoomHistoryListDeleteClick();
        String r3 = x0.k(R.string.title_voice_room_history_delete);
        String r5 = x0.k(R.string.btn_voice_room_history_cancel);
        f0 r1 = new f0(r3, x0.k(R.string.btn_voice_room_history_sure), r5, true, true, new C1529a(this));
        if (this.d != null) goto L5;
        this.d = new com.yy.framework.core.ui.dialog.frame.h(d());
    L5:
        this.d.x(r1);
        r0.onVoiceRoomHistoryListDeleteDialogShow();
    }
}
