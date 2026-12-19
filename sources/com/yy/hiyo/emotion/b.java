package com.yy.hiyo.emotion;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.g;
import com.yy.appbase.service.n;
import com.yy.appbase.service.q;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.l;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.emotion.base.customemoji.edit.EditCustomEmojiWindow;
import com.yy.hiyo.emotion.base.customemoji.edit.m;
import com.yy.hiyo.emotion.base.customemoji.j;
import com.yy.hiyo.im.base.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.im.srv.emoji.ECode;
import net.ihago.im.srv.emoji.FavorItem;
import net.ihago.im.srv.emoji.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends l implements m {

    @Nullable
    private EditCustomEmojiWindow a;

    @NotNull
    private final List<String> b;
    private int c;
    private int d;
    private int f;

    @NotNull
    private final com.yy.appbase.service.callback.m g;

    public static final class a implements com.yy.appbase.service.m {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.m
        public void onError(int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "errorMsg");
            EditCustomEmojiWindow r0 = b.yO(this.a);
            if (r0 == null) goto L5;
            r0.Fc();
        L5:
            com.yy.base.logger.m.l("CustomEmoji", " createEmoji failed,errod cod:" + r3 + " msg:" + r4, new Object[0]);
            b.zO(this.a, r3);
        }

        @Override // com.yy.appbase.service.m
        public void onSuccess(@NotNull List<FavorItem> r3) {
            Intrinsics.checkNotNullParameter(r3, "createItem");
            b.CO(this.a, r3);
            EditCustomEmojiWindow r0 = b.yO(this.a);
            if (r0 == null) goto L5;
            r0.Fc();
        L5:
            com.yy.base.logger.m.l("CustomEmoji", " createEmoji success,url:" + r3, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.emotion.b$b, reason: collision with other inner class name */
    public static final class C1804b implements g {
        final /* synthetic */ b a;

        C1804b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.g
        public void onError(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "errorMsg");
            EditCustomEmojiWindow r3 = b.yO(this.a);
            if (r3 == null) goto L5;
            r3.Fc();
        L5:
            ToastUtils.l(b.wO(this.a), R.string.toast_delete_failed);
        }

        @Override // com.yy.appbase.service.g
        public void onSuccess() {
            EditCustomEmojiWindow r0 = b.yO(this.a);
            if (r0 == null) goto L5;
            r0.Fc();
        L5:
            b.vO(this.a, true);
            ToastUtils.l(b.wO(this.a), R.string.tips_role_remove_success);
            b.xO(this.a).clear();
            EditCustomEmojiWindow r1 = b.yO(this.a);
            if (r1 == null) goto L8;
            r1.id(b.xO(this.a).size());
        L8:
            b.AO(this.a);
        }
    }

    public static final class c implements q {
        final /* synthetic */ b a;
        final /* synthetic */ boolean b;

        c(b r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.p
        public void S7(@NotNull List<FavorItem> r3) {
            Intrinsics.checkNotNullParameter(r3, "emojiList");
            b.BO(this.a, r3, this.b);
        }

        @Override // com.yy.appbase.service.q
        public void j5(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "errorMsg");
        }
    }

    public static final class d implements k.c {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.im.base.k.c
        public void a(@Nullable String r2, int r3, @Nullable Exception r4) {
            com.yy.base.logger.m.l("CustomEmoji", " upload failed,errod cod:" + r3, new Object[0]);
            if (r4 == null) goto L5;
            r4.printStackTrace();
        L5:
            EditCustomEmojiWindow r5 = b.yO(this.a);
            if (r5 == null) goto L9;
            r5.Fc();
            return;
        }

        @Override // com.yy.hiyo.im.base.k.c
        public void b(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "path");
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
            com.yy.base.logger.m.l("CustomEmoji", " upload success,url:" + r4, new Object[0]);
            b r5 = this.a;
            b.uO(r5, r4, r5.GO(), this.a.FO());
        }

        @Override // com.yy.hiyo.im.base.k.c
        public void c(@Nullable String r1, int r2, int r3) {
            this.a.MO(r2);
            this.a.LO(r3);
        }
    }

    public static final class e implements q {
        final /* synthetic */ b a;

        e(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.p
        public void S7(@NotNull List<FavorItem> r3) {
            Intrinsics.checkNotNullParameter(r3, "emojiList");
            b.BO(this.a, r3, false);
        }

        @Override // com.yy.appbase.service.q
        public void j5(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "errorMsg");
        }
    }

    public b(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = new ArrayList();
        this.c = 1;
        this.g = new com.yy.hiyo.emotion.a(this);
    }

    public static final /* synthetic */ void AO(b r0) {
        r0.JO();
    }

    public static final /* synthetic */ void BO(b r0, List r1, boolean r2) {
        r0.NO(r1, r2);
    }

    public static final /* synthetic */ void CO(b r0, List r1) {
        r0.OO(r1);
    }

    private final void DO(String r5, int r6, int r7) {
        n r0 = (n) getServiceManager().U(n.class);
        ArrayList r1 = new ArrayList();
        r1.add(Integer.valueOf(Source.S_ALBUM.getValue()));
        ArrayList r2 = new ArrayList();
        r2.add(r5);
        ArrayList r8 = new ArrayList();
        r8.add(Integer.valueOf(com.yy.hiyo.emotion.base.d.a.h(r6, r7)));
        r0.cq(r1, r2, r8, new a(this));
    }

    private final void EO(boolean r3) {
        ((n) getServiceManager().U(n.class)).o(true, new c(this, r3));
    }

    private final void HO(int r2) {
        if (r2 != ECode.NUMBER_LIMIT.getValue()) goto L8;
        EditCustomEmojiWindow r3 = this.a;
        if (r3 == null) goto L13;
        r3.cd();
        return;
    L13:
        return;
    L8:
        if (r2 != ECode.REVIEW_FAIL.getValue()) goto L15;
        EditCustomEmojiWindow r4 = this.a;
        if (r4 == null) goto L16;
        r4.Uc();
        return;
    L16:
        return;
    }

    private static final void IO(b r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        EditCustomEmojiWindow r0 = r2.a;
        if (r0 == null) goto L5;
        r0.Vc();
    L5:
        new k().a(r3, new d(r2));
    }

    private final void JO() {
        z.i().l(y.a(com.yy.appbase.notify.a.g0));
    }

    private final void KO() {
        EditCustomEmojiWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L6:
        this.mWindowMgr.r(this.a, true);
        ((n) getServiceManager().U(n.class)).o(true, new e(this));
        return;
    L5:
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.a = new EditCustomEmojiWindow(r1, this, "EditEmoji");
        goto L6
    }

    private final void NO(List<FavorItem> r4, boolean r5) {
        ArrayList r0 = new ArrayList();
        if (r5 == true) goto L5;
        r0.add(new com.yy.hiyo.emotion.base.customemoji.a(0));
    L5:
        Iterator<FavorItem> r6 = r4.iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        r0.add(new com.yy.hiyo.emotion.base.customemoji.edit.b(r6.next(), r5 ? 1 : 0));
        goto L7
    L9:
        EditCustomEmojiWindow r7 = this.a;
        if (r7 == null) goto L14;
        r7.hd(r0, r0.isEmpty(), r5);
        return;
    }

    private final void OO(List<FavorItem> r5) {
        ArrayList r0 = new ArrayList();
        Iterator<FavorItem> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r0.add(new com.yy.hiyo.emotion.base.customemoji.edit.b(r6.next(), 0));
        goto L4
    L6:
        EditCustomEmojiWindow r7 = this.a;
        if (r7 == null) goto L11;
        r7.kd(r0);
        return;
    }

    private final void resetData() {
        this.b.clear();
    }

    public static /* synthetic */ void tO(b r0, String r1) {
        IO(r0, r1);
    }

    public static final /* synthetic */ void uO(b r0, String r1, int r2, int r3) {
        r0.DO(r1, r2, r3);
    }

    public static final /* synthetic */ void vO(b r0, boolean r1) {
        r0.EO(r1);
    }

    public static final /* synthetic */ Context wO(b r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ List xO(b r0) {
        return r0.b;
    }

    public static final /* synthetic */ EditCustomEmojiWindow yO(b r0) {
        return r0.a;
    }

    public static final /* synthetic */ void zO(b r0, int r1) {
        r0.HO(r1);
    }

    public final int FO() {
        return this.f;
    }

    public final int GO() {
        return this.d;
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.edit.m
    public void KK(boolean r2) {
        if (r2 == true) goto L5;
        resetData();
    L5:
        if (this.c != 1) goto L7;
        j.a.g();
        return;
    L7:
        j.a.f();
    }

    public final void LO(int r1) {
        this.f = r1;
    }

    public final void MO(int r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.edit.m
    public void Pn() {
        if ((!this.b.isEmpty()) == true) goto L5;
        return;
    L5:
        if (this.c != 2) goto L7;
        j.a.l(this.b.size());
        return;
    L7:
        j.a.m(this.b.size());
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.edit.m
    public void Z9(boolean r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "favorID");
        if (r2 == false) goto L5;
        this.b.add(r3);
    L6:
        EditCustomEmojiWindow r4 = this.a;
        if (r4 == null) goto L10;
        r4.id(this.b.size());
    L10:
        if ((!this.b.isEmpty()) == true) goto L12;
        return;
    L12:
        if (this.c != 2) goto L14;
        j.a.r(this.b.size());
        return;
    L14:
        j.a.s(this.b.size());
        return;
    L5:
        this.b.remove(r3);
        goto L6
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.edit.m
    public void finishWindow() {
        EditCustomEmojiWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r3);
        int r0 = r3.what;
        if (r0 != com.yy.appbase.a.h.a) goto L6;
        this.c = r3.arg1;
        KO();
        return;
    L6:
        if (r0 != com.yy.framework.core.d.ALBUM_SELECTED_COUNT) goto L15;
        int r4 = r3.arg1;
        if (r4 > 0) goto L10;
        return;
    L10:
        if (this.c != 2) goto L12;
        j.a.h(r4);
        return;
    L12:
        j.a.i(r4);
        return;
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.edit.m
    public void lc() {
        ((com.yy.hiyo.camera.base.a) getServiceManager().U(com.yy.hiyo.camera.base.a.class)).nj("FTImSelectImage", 5, 1, this.g);
        if (this.c != 1) goto L5;
        j.a.e();
        return;
    L5:
        j.a.d();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(r2, this.a) == false) goto L11;
        resetData();
        EditCustomEmojiWindow r3 = this.a;
        if (r3 == null) goto L7;
        r3.Fc();
    L7:
        this.a = null;
        if (this.c != 2) goto L12;
        z.i().l(y.a(com.yy.appbase.notify.a.h0));
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.edit.m
    public void ul() {
        EditCustomEmojiWindow r0 = this.a;
        if (r0 == null) goto L5;
        r0.ad();
    L5:
        ((n) getServiceManager().U(n.class)).Gs(this.b, new C1804b(this));
        if ((!this.b.isEmpty()) == true) goto L8;
        return;
    L8:
        if (this.c != 2) goto L10;
        j.a.j(this.b.size());
        return;
    L10:
        j.a.k(this.b.size());
    }
}
