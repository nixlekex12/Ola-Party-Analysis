package com.yy.hiyo.channel.creator.window.family;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class FirstLevelRow extends LinearLayout {

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.a a;

    @NotNull
    private String b;

    @NotNull
    private String c;
    private boolean d;

    @JvmOverloads
    public FirstLevelRow(@NotNull Context r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6);
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        LayoutInflater r1 = LayoutInflater.from(r2);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.creator.databinding.a r0 = com.yy.hiyo.channel.creator.databinding.a.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Cre…rstLevelBinding::inflate)");
        this.a = r0;
        if (r6 == null) goto L10;
        TypedArray r7 = r5.obtainStyledAttributes(r6, new int[]{R.attr.rightIconVisible, R.attr.rightText, R.attr.title});
        Intrinsics.checkNotNullExpressionValue(r7, "context.obtainStyledAttr….styleable.FirstLevelRow)");
        String r8 = r7.getString(2);
        String r3 = r7.getString(1);
        r0.d.setText(r8);
        r0.c.setText(r3);
        setRightIconVisible(r7.getBoolean(0, false));
        r7.recycle();
    L10:
        this.b = "";
        this.c = "";
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r4 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");
        r0 = com.yy.hiyo.channel.creator.databinding.a.b(r4, this);
        goto L7
    }

    public final boolean getRightIconVisible() {
        return this.d;
    }

    @NotNull
    public final String getRightText() {
        return this.b;
    }

    @NotNull
    public final String getTitle() {
        return this.c;
    }

    public final void setRightIconVisible(boolean r4) {
        this.d = r4;
        RecycleImageView r0 = this.a.b;
        int r1 = 0;
        if (r4 == false) goto L5;
        int r2 = 0;
    L6:
        r0.setVisibility(r2);
        RecycleImageView r3 = this.a.b;
        if (r4 == false) goto L9;
        r1 = R.drawable.create_family_icon_more_black;
    L9:
        r3.setImageResource(r1);
        return;
    L5:
        r2 = 8;
        goto L6
    }

    public final void setRightText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.b = r2;
        this.a.c.setText(r2);
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.c = r2;
        this.a.d.setText(r2);
    }
}
