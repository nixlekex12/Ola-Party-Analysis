package com.yy.game.main.model.officialmsg.subscribe;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final View a;

    @NotNull
    private YYButton b;

    @NotNull
    private YYTextView c;

    @NotNull
    private final YYTextView d;

    public g(@NotNull Context r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "gameName");
        super(r5, R.style.normal_yydialog);
        View r7 = View.inflate(r5, R.layout.dialog_subsucribe_official_msg, null);
        Intrinsics.checkNotNullExpressionValue(r7, "inflate(context, R.layou…cribe_official_msg, null)");
        this.a = r7;
        setContentView(r7, new ViewGroup.LayoutParams(w0.d(315.0f), -2));
        View r0 = r7.findViewById(R.id.btn_follow);
        Intrinsics.checkNotNullExpressionValue(r0, "rootView.findViewById(R.id.btn_follow)");
        this.b = (YYButton) r0;
        View r1 = r7.findViewById(R.id.tv_not_follow);
        Intrinsics.checkNotNullExpressionValue(r1, "rootView.findViewById(R.id.tv_not_follow)");
        this.c = (YYTextView) r1;
        View r8 = r7.findViewById(R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(r8, "rootView.findViewById(R.id.tv_content)");
        YYTextView r9 = (YYTextView) r8;
        this.d = r9;
        d0 r2 = d0.a;
        String r3 = x0.k(R.string.desc_subscribe_official_msg_dialog);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.desc_…ribe_official_msg_dialog)");
        String r10 = String.format(r3, Arrays.copyOf(new Object[]{r6}, 1));
        Intrinsics.checkNotNullExpressionValue(r10, "format(format, *args)");
        r9.setText(r10);
    }

    @NotNull
    public final YYButton p() {
        return this.b;
    }

    @NotNull
    public final YYTextView r() {
        return this.c;
    }
}
