package com.yy.hiyo.channel.component.familygroup.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.n5;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyNoticeMsgView extends YYConstraintLayout {

    @NotNull
    private final n5 d;

    @JvmOverloads
    public FamilyNoticeMsgView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public FamilyNoticeMsgView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        n5 r8 = n5.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…ceMsgBtnBinding::inflate)");
        this.d = r8;
        setBackgroundResource(R.drawable.shape_family_notice_msg_btn);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = n5.b(r9, this);
        goto L7
    }

    public /* synthetic */ FamilyNoticeMsgView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r3() {
        this.d.d.setImageResource(R.drawable.icon_family_notice_msg);
        this.d.f.setText(x0.k(R.string.title_family_notice_msg));
        this.d.f.setTextColor(-1);
        this.d.f.setMaxLines(1);
        this.d.f.setTextSize(15.0f);
        this.d.b.setVisibility(8);
        this.d.g.setVisibility(0);
    }

    public final void s3() {
        this.d.d.setImageResource(R.drawable.icon_family_party_entrce);
        this.d.f.setText(x0.k(R.string.title_family_party_notice_msg));
        this.d.f.setTextColor(x0.b(R.color.color_ffd293));
        this.d.f.setTextSize(10.0f);
        this.d.f.setMaxLines(2);
        this.d.b.setVisibility(0);
        this.d.g.setVisibility(8);
    }
}
