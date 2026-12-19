package com.yy.hiyo.bbs.bussiness.tag.tagdetail.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.PostFilterParam;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.SexOption;
import com.yy.hiyo.bbs.databinding.y1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PostFilterView extends YYConstraintLayout {

    @NotNull
    private final y1 d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SexOption.values().length];
            r0[SexOption.MALE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[SexOption.FEMALE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[SexOption.ALL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public PostFilterView(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        y1 r7 = y1.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…stFilterBinding::inflate)");
        this.d = r7;
        r7.d.setText(x0.k(R.string.title_tag_detail_post_filter) + ":  ");
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = y1.b(r8, this);
        goto L7
    }

    public PostFilterView(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        y1 r7 = y1.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…stFilterBinding::inflate)");
        this.d = r7;
        r7.d.setText(x0.k(R.string.title_tag_detail_post_filter) + ":  ");
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = y1.b(r8, this);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setFilterInfo(@NotNull PostFilterParam r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.PARAM);
        StringBuilder r0 = new StringBuilder();
        SexOption r1 = r8.c();
        int r2 = a.a[r1.ordinal()];
        boolean r3 = true;
        if (r2 != 1) goto L5;
        Drawable r4 = x0.e(R.drawable.icon_bbs_filter_male);
        r4.setBounds(0, 0, CommonExtensionsKt.d(12).intValue(), CommonExtensionsKt.d(12).intValue());
        this.d.c.setCompoundDrawables(r4, null, null, null);
        int r5 = R.string.title_tag_detail_post_filter_male;
    L12:
        r0.append(x0.k(r5));
    L13:
        Integer r6 = (Integer) r8.b().c();
        int r7 = PostFilterParam.f;
        if (r6 == null) goto L24;
        if (r6.intValue() != r7) goto L24;
        Integer r9 = (Integer) r8.b().d();
        int r10 = PostFilterParam.g;
        if (r9 == null) goto L24;
        if (r9.intValue() != r10) goto L24;
    L31:
        if (r8.d() == false) goto L40;
        if (r0.length() <= 0) goto L35;
        boolean r11 = true;
    L36:
        if (r11 == false) goto L38;
        r0.append(", ");
    L38:
        r0.append(x0.k(R.string.title_tag_detail_post_filter_same_city));
        goto L40
    L35:
        r11 = false;
    L40:
        if (r0.length() == 0) goto L43;
        r3 = false;
    L43:
        if (r3 == false) goto L45;
        r0.append(x0.k(R.string.title_tag_detail_post_filter_all));
    L45:
        this.d.c.setText(r0.toString());
        return;
    L24:
        if (r0.length() <= 0) goto L26;
        boolean r12 = true;
    L27:
        if (r12 == false) goto L29;
        r0.append(", ");
    L29:
        StringBuilder r13 = new StringBuilder();
        r13.append(r8.b().c());
        r13.append('-');
        r13.append(r8.b().d());
        r0.append(r13.toString());
        goto L31
    L26:
        r12 = false;
        goto L27
    L5:
        if (r2 != 2) goto L7;
        Drawable r14 = x0.e(R.drawable.icon_bbs_filter_female);
        r14.setBounds(0, 0, CommonExtensionsKt.d(12).intValue(), CommonExtensionsKt.d(12).intValue());
        this.d.c.setCompoundDrawables(r14, null, null, null);
        r5 = R.string.title_tag_detail_post_filter_female;
        goto L12
    L7:
        if (r2 != 3) goto L13;
        this.d.c.setCompoundDrawables(null, null, null, null);
        goto L13
    }
}
