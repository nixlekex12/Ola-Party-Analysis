package com.yy.hiyo.teamup.list.player;

import android.content.Context;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends com.yy.framework.core.k implements a {

    @Nullable
    private TeamUpPlayerWindow a;

    @Nullable
    private TeamUpPlayerWindow2 b;

    public b(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        int r5 = r4.what;
        if (r5 != com.yy.appbase.a.r.c) goto L9;
        if (this.a != null) goto L13;
        Context r0 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r0, "mContext");
        TeamUpPlayerWindow r6 = new TeamUpPlayerWindow(r0, this);
        this.a = r6;
        AbstractWindow r7 = r6;
    L7:
        this.mWindowMgr.r(r7, true);
        return;
    L13:
        return;
    L9:
        if (r5 == com.yy.appbase.a.r.d) goto L11;
        return;
    L11:
        if (this.b != null) goto L16;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        TeamUpPlayerWindow2 r8 = new TeamUpPlayerWindow2(r1, this);
        this.b = r8;
        r7 = r8;
        goto L7
    }

    @Override // com.yy.hiyo.teamup.list.player.a
    public void onBack() {
        FragmentActivity r0 = getActivity();
        if (r0 == null) goto L5;
        r0.onBackPressed();
    L5:
        this.a = null;
        this.b = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
        this.b = null;
    }
}
