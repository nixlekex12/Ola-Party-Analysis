package com.yy.hiyo.user.profile.label;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.appbase.unifyconfig.config.data.ProfileLabelData;
import com.yy.appbase.unifyconfig.config.h9;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class i {

    @NotNull
    public static final i a = null;

    public interface a {
        void a(@NotNull List<? extends ProfileLabel> r1, @Nullable Map<String, Integer> r2);
    }

    static {
        a = new i();
    }

    private i() {
    }

    public static /* synthetic */ void a(a r0, ArrayList r1, HashMap r2) {
        j(r0, r1, r2);
    }

    public static /* synthetic */ void b(h9 r0, List r1, boolean r2, int r3, ArrayList r4, a r5) {
        f(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void c(a r0, ArrayList r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void d(com.yy.appbase.unifyconfig.config.a r0, ArrayList r1, List r2, int r3, HashMap r4, a r5) {
        i(r0, r1, r2, r3, r4, r5);
    }

    private static final void f(h9 r5, List r6, boolean r7, int r8, final ArrayList r9, final a r10) {
        Intrinsics.checkNotNullParameter(r5, "$config");
        Intrinsics.checkNotNullParameter(r6, "$list");
        Intrinsics.checkNotNullParameter(r9, "$dataList");
        Intrinsics.checkNotNullParameter(r10, "$listener");
        Iterator<ProfileLabelData> r11 = r5.a().iterator();
    L4:
        if (r11.hasNext() == false) goto L21;
        ProfileLabelData r0 = r11.next();
        if (r0.getItemsArray() == null) goto L4;
        Iterator<ProfileLabel> r1 = r0.getItemsArray().iterator();
    L9:
        if (r1.hasNext() == false) goto L4;
        ProfileLabel r2 = r1.next();
        if (r6.contains(Integer.valueOf(r2.getItemId())) == false) goto L9;
        if (r7 == false) goto L20;
        if (r2.getSex() == null) goto L20;
        Integer r3 = r2.getSex();
        if (r3 == null) goto L9;
        if (r3.intValue() != r8) goto L9;
    L20:
        ProfileLabel r4 = new ProfileLabel();
        r4.setItemId(r2.getItemId());
        r4.setName(r2.getName());
        r4.setColor(r2.getColor());
        r4.setSex(r2.getSex());
        r4.setType(1);
        r4.setCategory(r0.getCateName());
        r9.add(r4);
        goto L9
    L21:
        u.W(new g(r10, r9));
    }

    private static final void g(a r1, ArrayList r2) {
        Intrinsics.checkNotNullParameter(r1, "$listener");
        Intrinsics.checkNotNullParameter(r2, "$dataList");
        r1.a(r2, null);
    }

    private static final void i(com.yy.appbase.unifyconfig.config.a r8, final ArrayList r9, List r10, int r11, final HashMap r12, final a r13) {
        Intrinsics.checkNotNullParameter(r9, "$dataList");
        Intrinsics.checkNotNullParameter(r10, "$list");
        Intrinsics.checkNotNullParameter(r12, "$tempMaps");
        Intrinsics.checkNotNullParameter(r13, "$listener");
        Iterator<ProfileLabelData> r14 = ((h9) r8).a().iterator();
        int r1 = 0;
    L4:
        if (r14.hasNext() == false) goto L21;
        ProfileLabelData r2 = r14.next();
        ProfileLabel r3 = new ProfileLabel();
        r3.setName(r2.getCateName());
        r3.setItemId(0);
        r3.setType(0);
        r9.add(r3);
        if (r2.getItemsArray() == null) goto L20;
        Iterator<ProfileLabel> r4 = r2.getItemsArray().iterator();
    L9:
        if (r4.hasNext() == false) goto L20;
        ProfileLabel r5 = r4.next();
        if (r10.contains(r5) == true) goto L9;
        if (r5.getSex() == null) goto L19;
        Integer r6 = r5.getSex();
        if (r6 == null) goto L9;
        if (r11 != r6.intValue()) goto L9;
    L19:
        ProfileLabel r7 = new ProfileLabel();
        r7.setItemId(r5.getItemId());
        r7.setName(r5.getName());
        r7.setColor(r5.getColor());
        r7.setSex(r5.getSex());
        r7.setType(1);
        r7.setCategory(r2.getCateName());
        r9.add(r7);
        r1 = r1 + 1;
    L20:
        r1 = r1 + 1;
        String r15 = r2.getCateName();
        Intrinsics.checkNotNullExpressionValue(r15, "categoryLabel.cateName");
        r12.put(r15, Integer.valueOf(r1));
        goto L4
    L21:
        u.W(new h(r13, r9, r12));
    }

    private static final void j(a r1, ArrayList r2, HashMap r3) {
        Intrinsics.checkNotNullParameter(r1, "$listener");
        Intrinsics.checkNotNullParameter(r2, "$dataList");
        Intrinsics.checkNotNullParameter(r3, "$tempMaps");
        r1.a(r2, r3);
    }

    public final void e(final boolean r9, int r10, @NotNull final List<Integer> r11, @NotNull final a r12) {
        Intrinsics.checkNotNullParameter(r11, "list");
        Intrinsics.checkNotNullParameter(r12, "listener");
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PROFILE_LABEL);
        if (r0 == null) goto L10;
        final h9 r2 = (h9) r0;
        final ArrayList r6 = new ArrayList();
        if (r11.isEmpty() == false) goto L8;
        r12.a(r6, null);
        return;
    L8:
        final int r5 = k(r10);
        u.q(new e(r2, r11, r9, r5, r6, r12));
        return;
    }

    public final void h(@NotNull final List<? extends ProfileLabel> r10, int r11, @NotNull final a r12) {
        Intrinsics.checkNotNullParameter(r10, "list");
        Intrinsics.checkNotNullParameter(r12, "listener");
        final com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.PROFILE_LABEL);
        if ((r3 instanceof h9) == false) goto L6;
        final ArrayList r4 = new ArrayList();
        final HashMap r7 = new HashMap();
        final int r6 = k(r11);
        u.q(new f(r3, r4, r10, r6, r7, r12));
        return;
    }

    public final int k(int r1) {
        if (r1 == 0) goto L4;
        return r1;
    L4:
        return r1 + 2;
    }
}
