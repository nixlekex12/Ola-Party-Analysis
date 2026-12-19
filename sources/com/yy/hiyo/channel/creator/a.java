package com.yy.hiyo.channel.creator;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.service.c0;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final C1376a b = null;

    @NotNull
    private final c0 a;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.creator.a$a, reason: collision with other inner class name */
    public static final class C1376a {
        private C1376a() {
        }

        public /* synthetic */ C1376a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.j.a {
        final /* synthetic */ com.yy.hiyo.channel.base.bean.create.a a;
        final /* synthetic */ a b;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> c;
        final /* synthetic */ Context d;

        b(com.yy.hiyo.channel.base.bean.create.a r1, a r2, com.yy.appbase.callback.b<Boolean> r3, Context r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void a(int r3, @NotNull String r4, @NotNull Exception r5) {
            Intrinsics.checkNotNullParameter(r4, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "e");
            com.yy.base.logger.m.l("ChannelCreateManager", "onError, errorCode:%d, errorTip:%s", new Object[]{Integer.valueOf(r3), r4});
            if (r3 == 1016) goto L5;
            ToastUtils.l(this.d, R.string.check_network_and_retry);
        L5:
            com.yy.appbase.callback.b<Boolean> r6 = this.c;
            if (r6 == null) goto L9;
            r6.W8(-1, "onError", new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void b(@Nullable Long r5) {
            com.yy.appbase.callback.b<Boolean> r0 = this.c;
            if (r0 == null) goto L6;
            r0.W8(ECode.FAMILY_CREATE_FROZE.getValue(), "onFamilyCreateFroze", new Object[]{r5});
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void c(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "msgTip");
            com.yy.appbase.callback.b<Boolean> r0 = this.c;
            if (r0 == null) goto L6;
            r0.W8(-1, "onFailByGroupNumLimit", new Object[0]);
        L6:
            if (this.a != null) goto L9;
            return;
        L9:
            if (TextUtils.isEmpty(r6) == true) goto L11;
            ToastUtils.q(this.d, r6, 0);
            return;
        L11:
            int r7 = this.a.s;
            if (r7 != 1) goto L16;
            Context r8 = this.d;
            int r1 = R.string.tips_channel_group_num_limit;
        L14:
            ToastUtils.l(r8, r1);
            return;
        L16:
            if (r7 != 2) goto L20;
            r8 = this.d;
            r1 = R.string.tips_room_num_limit;
            goto L14
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void d(@NotNull com.yy.hiyo.channel.base.bean.create.a r6, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r6, "params");
            Intrinsics.checkNotNullParameter(r7, "msgTip");
            com.yy.appbase.callback.b<Boolean> r0 = this.c;
            if (r0 == null) goto L6;
            r0.W8(-1, "onContainSensitiveWord", new Object[0]);
        L6:
            if (TextUtils.isEmpty(r7) == true) goto L8;
            ToastUtils.q(this.d, r7, 0);
            return;
        L8:
            int r8 = r6.s;
            if (r8 != 1) goto L13;
            Context r9 = this.d;
            int r10 = R.string.tips_channel_name_sensitive;
        L11:
            ToastUtils.l(r9, r10);
            return;
        L13:
            if (r8 != 2) goto L17;
            r9 = this.d;
            r10 = R.string.tips_room_name_sensitive;
            goto L11
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void e(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "msgTip");
            if (TextUtils.isEmpty(r4) == true) goto L5;
            ToastUtils.q(this.d, r4, 0);
        L6:
            com.yy.appbase.callback.b<Boolean> r5 = this.c;
            if (r5 == null) goto L10;
            r5.W8(-1, "onNoPermission", new Object[0]);
            return;
        L10:
            return;
        L5:
            ToastUtils.l(this.d, R.string.tips_channel_no_permission);
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void f(@Nullable String r3) {
            if (TextUtils.isEmpty(r3) == true) goto L5;
            ToastUtils.q(this.d, r3, 0);
        L6:
            com.yy.appbase.callback.b<Boolean> r4 = this.c;
            if (r4 == null) goto L10;
            r4.O1(Boolean.TRUE, new Object[0]);
            return;
        L10:
            return;
        L5:
            ToastUtils.l(this.d, R.string.create_channel_in_verify_tips);
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void g(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "msgTip");
            if (TextUtils.isEmpty(r4) == true) goto L5;
            ToastUtils.q(this.d, r4, 0);
        L6:
            com.yy.appbase.callback.b<Boolean> r5 = this.c;
            if (r5 == null) goto L10;
            r5.W8(-1, "onNoUseOldVersion", new Object[0]);
            return;
        L10:
            return;
        L5:
            ToastUtils.l(this.d, R.string.tips_channel_app_version_no_match);
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void h(@NotNull ChannelDetailInfo r11) {
            Intrinsics.checkNotNullParameter(r11, "channelInfo");
            if (this.a.E == false) goto L13;
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.d.f;
            EnterParam r2 = EnterParam.obtain(r11.baseInfo.gid, 23);
            boolean r3 = r11.extInfo.isShowGamePanel;
            r2.isShowGamePanel = r3;
            r2.canAutoOpenDrawerList = !r3;
            r2.mFromCreateParams = this.a;
            com.yy.hiyo.game.service.f r4 = (com.yy.hiyo.game.service.f) a.a(this.b).U(com.yy.hiyo.game.service.f.class);
            if (r4 == null) goto L11;
            GameInfo r5 = r4.qw();
            if (r5 == null) goto L11;
            String r6 = r5.gid;
            if (r6 == null) goto L11;
        L12:
            r2.inGameId = r6;
            r2.entryInfo = new EntryInfo(FirstEntType.CREATE_CHANNEL, this.a.f927J, null, 4, null);
            r0.obj = r2;
            com.yy.framework.core.v.r().v(r0);
        L11:
            r6 = "";
        L13:
            com.yy.appbase.callback.b<Boolean> r1 = this.c;
            if (r1 == null) goto L17;
            r1.O1(Boolean.TRUE, new Object[]{r11.baseInfo.getChannelId(), r11.baseInfo.channelTemplateId});
            return;
        }
    }

    static {
        b = new C1376a(null);
    }

    public a(@NotNull c0 r2) {
        Intrinsics.checkNotNullParameter(r2, "serviceManager");
        this.a = r2;
    }

    public static final /* synthetic */ c0 a(a r0) {
        return r0.a;
    }

    public final void b(@NotNull Context r3, @NotNull com.yy.hiyo.channel.base.bean.create.a r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "params");
        ((com.yy.hiyo.channel.base.l) this.a.U(com.yy.hiyo.channel.base.l.class)).Pj(r4, new b(r4, this, r5, r3));
    }
}
