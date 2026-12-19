package com.yy.hiyo.channel.module.roomrecordpage;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.i4;
import com.yy.hiyo.channel.module.roomrecordpage.historyrecord.HistoryRoomRecordPage;
import com.yy.hiyo.channel.module.roomrecordpage.watchlist.ReminderRoomListPage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RoomRecordPageWindow extends LifecycleWindow2 {

    @NotNull
    private final h f;
    private final boolean g;

    @NotNull
    private final i4 h;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ RoomRecordPageWindow a;

        public a(RoomRecordPageWindow r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            if (RoomRecordPageWindow.Cc(this.a) == false) goto L5;
            Context r1 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r1, "context");
            AttributeSet r3 = null;
            View r0 = new ReminderRoomListPage(r1, r3, 2, 0 == true ? 1 : 0);
        L6:
            RoomRecordPageWindow.Bc(this.a).d.c(r0);
            return;
        L5:
            r0 = new HistoryRoomRecordPage(this.a.getContext());
            goto L6
        }
    }

    public RoomRecordPageWindow(@NotNull com.yy.hiyo.mvp.base.h r5, @NotNull h r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        Intrinsics.checkNotNullParameter(r6, "mController");
        super(r5, r6, "RoomRecordPageWindow");
        this.f = r6;
        this.g = r7;
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        boolean r10 = true;
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r3 = true;
    L7:
        i4 r11 = i4.c(r2, r8, r3);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…cordPageBinding::inflate)");
        this.h = r11;
        r11.b.setOnClickListener(new i(this));
        YYTextView r12 = r11.f;
        if (this.g == false) goto L18;
        int r13 = R.string.r_r_p_watch_page_title;
    L19:
        r12.setText(x0.k(r13));
        return;
    L18:
        r13 = R.string.r_r_p_history_page_title;
        goto L19
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r14 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        if (r8 != null) goto L14;
        r10 = false;
    L14:
        r11 = i4.c(r14, r8, r10);
        goto L15
    }

    private static final void Ac(RoomRecordPageWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Context r2 = r0.getContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) r2).onBackPressed();
    }

    public static final /* synthetic */ i4 Bc(RoomRecordPageWindow r0) {
        return r0.h;
    }

    public static final /* synthetic */ boolean Cc(RoomRecordPageWindow r0) {
        return r0.g;
    }

    public static /* synthetic */ void xc(RoomRecordPageWindow r0, View r1) {
        Ac(r0, r1);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.h.c;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.architecture.LifecycleWindow2, com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        u.X(new a(this), 200);
    }
}
