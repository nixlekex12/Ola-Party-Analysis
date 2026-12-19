package com.yy.hiyo.record.common.component;

import android.content.Context;
import android.content.Intent;
import android.os.Environment;
import android.os.StatFs;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.record.record.page.RecordPagePresenter;
import com.yy.hiyo.record.record.viewmodel.RecordPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a implements k {

    @NotNull
    private final String a;
    private final long b;

    @Nullable
    private Context c;

    @Nullable
    private com.yy.hiyo.mvp.base.h d;

    @Nullable
    private ViewGroup f;

    @Nullable
    private l g;

    @Nullable
    private RecordPagePresenter h;

    @Nullable
    private com.yy.hiyo.record.record.viewmodel.b i;

    @NotNull
    private String j;

    /* JADX INFO: renamed from: com.yy.hiyo.record.common.component.a$a, reason: collision with other inner class name */
    public static final class C2256a implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ a a;

        C2256a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.hiyo.videorecord.utils.a.a.f("storage_cancel_click");
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.hiyo.videorecord.utils.a.a.f("storage_clear_click");     // Catch: Exception -> L4
            Intent r0 = new Intent("android.settings.INTERNAL_STORAGE_SETTINGS");     // Catch: Exception -> L4
            Context r1 = this.a.d();     // Catch: Exception -> L4
            Intrinsics.e(r1);     // Catch: Exception -> L4
            r1.startActivity(r0);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.yy.base.logger.m.d(a.a(this.a), "start Activity fail: " + e.getMessage(), new Object[0]);
        }
    }

    public a() {
        this.a = "BaseRecordComponen";
        this.b = 104857600;
        this.j = "0";
    }

    public static final /* synthetic */ String a(a r0) {
        return r0.a;
    }

    public void G5(int r1) {
    }

    public void b(long r2) {
        com.yy.base.logger.m.l(this.a, "changeMode", new Object[0]);
    }

    public final boolean c() {
        if (Intrinsics.c("mounted", Environment.getExternalStorageState()) == false) goto L10;
        StatFs r0 = new StatFs(Environment.getExternalStorageDirectory().getPath());
        long r2 = r0.getBlockSizeLong() * r0.getAvailableBlocksLong();
        if (r2 < this.b) goto L7;
        boolean r1 = true;
    L8:
        com.yy.base.logger.m.l(this.a, "availableStorage==" + r2, new Object[0]);
        return r1;
    L7:
        r1 = false;
        goto L8
    L10:
        return false;
    }

    @Nullable
    protected final Context d() {
        return this.c;
    }

    public final long e() {
        if (this.h != null) goto L5;
        com.yy.hiyo.mvp.base.h r0 = this.d;
        Intrinsics.e(r0);
        this.h = (RecordPagePresenter) r0.getPresenter(RecordPagePresenter.class);
    L5:
        RecordPagePresenter r1 = this.h;
        Intrinsics.e(r1);
        return r1.cf();
    }

    @NotNull
    public abstract String f();

    @NotNull
    protected final String g() {
        return this.j;
    }

    @Nullable
    protected final ViewGroup h() {
        return this.f;
    }

    @Nullable
    protected final com.yy.hiyo.mvp.base.h i() {
        return this.d;
    }

    @Nullable
    protected final com.yy.hiyo.record.record.viewmodel.b j() {
        return this.i;
    }

    @Nullable
    protected final l k() {
        return this.g;
    }

    public abstract void o();

    public abstract void p();

    public final void q(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull ViewGroup r3) {
        Intrinsics.checkNotNullParameter(r2, "montext");
        Intrinsics.checkNotNullParameter(r3, "rootView");
        this.d = r2;
        this.c = r2.getContext();
        this.f = r3;
        this.g = (l) r2.getPresenter(RecordUIComponentPresenter.class);
        this.i = (com.yy.hiyo.record.record.viewmodel.b) r2.getPresenter(RecordPresenter.class);
        o();
        p();
    }

    public void r() {
    }

    public void s() {
    }

    public void t() {
    }

    public void u() {
    }

    public void v() {
    }

    public void w() {
    }

    public void x(int r1) {
    }

    public final void y(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        this.j = r2;
    }

    public final void z() {
        com.yy.appbase.ui.dialog.i0 r0 = new com.yy.appbase.ui.dialog.i0.d().f(x0.k(R.string.storage_not_enough_go_clear)).g(x0.k(R.string.record_exit_cancel)).j(x0.k(R.string.storage_not_enough_title)).i(1).d(new C2256a(this)).a();
        com.yy.hiyo.mvp.base.h r2 = this.d;
        Intrinsics.e(r2);
        new com.yy.framework.core.ui.dialog.frame.h(r2.getContext()).x(r0);
        com.yy.hiyo.videorecord.utils.a.a.f("storage_pop_show");
    }
}
