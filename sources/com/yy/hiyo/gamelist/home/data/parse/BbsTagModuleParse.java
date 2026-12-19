package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.bbs.base.bean.z0;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class BbsTagModuleParse extends com.yy.hiyo.gamelist.home.data.parse.a {

    @NotNull
    private List<z0> b;

    @NotNull
    private String c;

    @NotNull
    private ConcurrentHashMap<String, Function1<List<z0>, Unit>> d;

    public static final class a implements com.yy.appbase.callback.b<List<? extends z0>> {
        final /* synthetic */ Ref$ObjectRef<String> a;
        final /* synthetic */ BbsTagModuleParse b;
        final /* synthetic */ List<String> c;

        a(Ref$ObjectRef<String> r1, BbsTagModuleParse r2, List<String> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends z0> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.logger.m.d("HomeUiParse_BbsTag", "requestTagWithPostList error: " + this.c, new Object[0]);
            Function1 r4 = (Function1) BbsTagModuleParse.g(this.b).get(this.a.element);
            if (r4 == null) goto L5;
            r4.invoke(BbsTagModuleParse.f(this.b));
        L5:
            BbsTagModuleParse.g(this.b).remove(this.a.element);
        }

        public void a(@NotNull List<z0> r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, "tagBeanList");
            Intrinsics.checkNotNullParameter(r4, "ext");
            if ((!r3.isEmpty()) == false) goto L13;
            BbsTagModuleParse r0 = this.b;
            Object r5 = r4[0];
            if ((r5 instanceof String) == false) goto L7;
            String r6 = (String) r5;
        L8:
            if (r6 != null) goto L10;
            r6 = "100";
        L10:
            BbsTagModuleParse.j(r0, r6);
            BbsTagModuleParse.i(this.b, r3);
            Function1 r7 = (Function1) BbsTagModuleParse.g(this.b).get(this.a.element);
            if (r7 == null) goto L13;
            r7.invoke(r3);
            goto L13
        L7:
            r6 = null;
        L13:
            BbsTagModuleParse.g(this.b).remove(this.a.element);
        }
    }

    public BbsTagModuleParse(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
        this.b = kotlin.collections.r.m();
        this.c = "100";
        this.d = new ConcurrentHashMap();
    }

    public static /* synthetic */ void e(List r0, Ref$ObjectRef r1, BbsTagModuleParse r2, com.yy.hiyo.bbs.base.service.j r3) {
        l(r0, r1, r2, r3);
    }

    public static final /* synthetic */ List f(BbsTagModuleParse r0) {
        return r0.b;
    }

    public static final /* synthetic */ ConcurrentHashMap g(BbsTagModuleParse r0) {
        return r0.d;
    }

    public static final /* synthetic */ String h(BbsTagModuleParse r0) {
        return r0.c;
    }

    public static final /* synthetic */ void i(BbsTagModuleParse r0, List r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void j(BbsTagModuleParse r0, String r1) {
        r0.c = r1;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void k(Tab r7, Function1<? super List<z0>, Unit> r8) {
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = "";
        List<Item> r9 = r7.Items;
        if (r9 == null) goto L8;
        List r2 = new ArrayList(kotlin.collections.r.w(r9, 10));
        Iterator<T> r10 = r9.iterator();
    L6:
        if (r10.hasNext() == false) goto L9;
        Item r3 = (Item) r10.next();
        r0.element = ((String) r0.element) + '-' + r3.ItemID;
        r2.add(r3.ItemID);
    L9:
        if (r2 != null) goto L11;
        r2 = kotlin.collections.r.m();
    L11:
        final List r11 = kotlin.collections.r.X0(r2);
        com.yy.base.logger.m.l("HomeUiParse_BbsTag", "requestTags, " + r11 + ", " + ((String) r0.element), new Object[0]);
        if (r11.isEmpty() == false) goto L14;
        return;
    L14:
        List<z0> r4 = this.b;
        ArrayList r5 = new ArrayList(kotlin.collections.r.w(r4, 10));
        Iterator<T> r1 = r4.iterator();
    L16:
        if (r1.hasNext() == false) goto L19;
        r5.add(((z0) r1.next()).c().getMTopicId());
        goto L16
    L19:
        if (Intrinsics.c(r11, r5) == false) goto L23;
        r8.invoke(this.b);
        return;
    L23:
        if (this.d.get(r0.element) == null) goto L26;
        this.d.put((String) r0.element, (Function1<List<z0>, Unit>) r8);
        return;
    L26:
        this.d.put((String) r0.element, (Function1<List<z0>, Unit>) r8);
        com.yy.appbase.service.c0 r12 = ServiceManagerProxy.d();
        if (r12 == null) goto L32;
        r12.d(com.yy.hiyo.bbs.base.service.j.class, new l(r11, r0, this));
        return;
    L32:
        return;
    L8:
        r2 = null;
        goto L9
    }

    private static final void l(List r1, Ref$ObjectRef r2, BbsTagModuleParse r3, com.yy.hiyo.bbs.base.service.j r4) {
        Intrinsics.checkNotNullParameter(r1, "$tagIds");
        Intrinsics.checkNotNullParameter(r2, "$requestTagIdString");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r4.La(r1, new a(r2, r3, r1));
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r5, @NotNull TabStatic r6, @NotNull Tab r7) {
        Intrinsics.checkNotNullParameter(r5, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r6, "tabStatic");
        Intrinsics.checkNotNullParameter(r7, "tab");
        com.yy.base.logger.m.l("HomeUiParse_BbsTag", "parse " + r7.ModelID + ", " + r6.TID, new Object[0]);
        final LinearModuleItemData r8 = d().n(r5, r6, r7, new BbsTagModuleItemData());
        StringBuilder r9 = new StringBuilder();
        r9.append(com.yy.base.env.a.a());
        r9.append("bbs/tag/square");
        r8.jumpUri = r9.toString();
        r8.moduleMarginBottom = 0;
        r8.moduleMarginTop = 0;
        r8.moduleMoreTop = com.yy.base.utils.w0.d(7.0f);
        k(r7, new BbsTagModuleParse$parse$1$1(r8, this));
        return r8;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r4, @NotNull TabStatic r5) {
        Intrinsics.checkNotNullParameter(r4, "tab");
        Intrinsics.checkNotNullParameter(r5, "tabStatic");
        Long r6 = r5.UIType;
        long r0 = TabUIType.TabUITypeTalkTopicTag.getValue();
        if (r6 != null) goto L6;
    L8:
        return false;
    L6:
        if (r6.longValue() != r0) goto L8;
        return true;
    }
}
