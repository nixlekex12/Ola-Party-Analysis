package com.yy.hiyo.user.profile.label;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.appbase.unifyconfig.config.data.ProfileLabelData;
import com.yy.appbase.unifyconfig.config.h9;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends com.yy.framework.core.k implements com.yy.hiyo.user.base.a {

    @NotNull
    private ArrayList<ProfileLabel> a;

    @NotNull
    private ArrayList<Integer> b;
    private boolean c;

    public c(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = new ArrayList();
        this.b = new ArrayList();
        z.i().p(com.yy.framework.core.e.r, this);
    }

    public static /* synthetic */ void tO(h9 r0, List r1, List r2, Function1 r3) {
        vO(r0, r1, r2, r3);
    }

    public static /* synthetic */ void uO(Function1 r0, List r1) {
        wO(r0, r1);
    }

    private static final void vO(h9 r5, List r6, final List r7, final Function1 r8) {
        Intrinsics.checkNotNullParameter(r6, "$labelIds");
        Intrinsics.checkNotNullParameter(r7, "$items");
        Intrinsics.checkNotNullParameter(r8, "$callback");
        Iterator<ProfileLabelData> r9 = r5.a().iterator();
    L4:
        if (r9.hasNext() == false) goto L13;
        ProfileLabelData r0 = r9.next();
        if (r0.getItemsArray() == null) goto L4;
        Iterator<ProfileLabel> r1 = r0.getItemsArray().iterator();
    L9:
        if (r1.hasNext() == false) goto L4;
        ProfileLabel r2 = r1.next();
        if (r6.indexOf(Integer.valueOf(r2.getItemId())) == (-1)) goto L9;
        ProfileLabel r3 = new ProfileLabel();
        r3.setItemId(r2.getItemId());
        r3.setName(r2.getName());
        r3.setColor(r2.getColor());
        r3.setSex(r2.getSex());
        r3.setType(1);
        r3.setCategory(r0.getCateName());
        r7.add(r3);
        goto L9
    L13:
        u.W(new b(r8, r7));
    }

    private static final void wO(Function1 r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "$items");
        r1.invoke(r2);
    }

    @Override // com.yy.hiyo.user.base.a
    public void Ig(@NotNull List<? extends ProfileLabel> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.a.addAll(r2);
        this.c = true;
    }

    @Override // com.yy.hiyo.user.base.a
    public void OB(@NotNull ArrayList<ProfileLabel> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.a = new ArrayList(r2);
        this.c = true;
    }

    @Override // com.yy.hiyo.user.base.a
    public void P6(@NotNull List<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.b.addAll(r2);
        this.c = true;
    }

    @Override // com.yy.hiyo.user.base.a
    @NotNull
    public ArrayList<ProfileLabel> Vt() {
        return new ArrayList(this.a);
    }

    @Override // com.yy.hiyo.user.base.a
    @NotNull
    public List<ProfileLabel> f5(int r6) {
        if ((!this.a.isEmpty()) == false) goto L17;
        int r7 = i.a.k(r6);
        ArrayList<Integer> r0 = new ArrayList();
        ArrayList<ProfileLabel> r1 = new ArrayList();
        Iterator<T> r2 = this.a.iterator();
    L6:
        if (r2.hasNext() == false) goto L15;
        ProfileLabel r3 = (ProfileLabel) r2.next();
        if (r3.getSex() == null) goto L14;
        Integer r4 = r3.getSex();
        if (r4 == null) goto L6;
        if (r4.intValue() != r7) goto L6;
    L14:
        r0.add(Integer.valueOf(r3.getItemId()));
        r1.add(r3);
        goto L6
    L15:
        this.b = r0;
        this.a = r1;
    L17:
        return new ArrayList(this.a);
    }

    @Override // com.yy.hiyo.user.base.a
    public void gA(@NotNull final List<Integer> r4, @NotNull final Function1<? super List<? extends ProfileLabel>, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "labelIds");
        Intrinsics.checkNotNullParameter(r5, "callback");
        final ArrayList r0 = new ArrayList();
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.PROFILE_LABEL);
        if ((r1 instanceof h9) == false) goto L5;
        final h9 r2 = (h9) r1;
    L7:
        if ((!r4.isEmpty()) == false) goto L10;
        if (r2 == null) goto L10;
        u.q(new a(r2, r4, r0, r5));
        return;
    L10:
        r5.invoke(r0);
        return;
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.hiyo.user.base.a
    @NotNull
    public ArrayList<Integer> getIds() {
        return new ArrayList(this.b);
    }

    @Override // com.yy.hiyo.user.base.a
    public boolean iw() {
        return this.c;
    }

    @Override // com.yy.hiyo.user.base.a
    public void lx(@NotNull ArrayList<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.b = new ArrayList(r2);
        this.c = true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r2) {
        super.notify(r2);
        if (r2 == null) goto L5;
        Integer r3 = Integer.valueOf(r2.a);
    L6:
        int r0 = com.yy.framework.core.e.r;
        if (r3 != null) goto L10;
        return;
    L10:
        if (r3.intValue() != r0) goto L13;
        this.a.clear();
        this.b.clear();
        this.c = false;
        return;
    L13:
        return;
    L5:
        r3 = null;
        goto L6
    }
}
