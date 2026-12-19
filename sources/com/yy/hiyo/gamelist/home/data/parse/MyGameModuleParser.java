package com.yy.hiyo.gamelist.home.data.parse;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.p1;
import com.yy.hiyo.gamelist.base.service.mygame.MyGameModuleData;
import com.yy.hiyo.gamelist.home.adapter.item.mygame.MyGameItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.GameItemStatic;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class MyGameModuleParser extends e {

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @Nullable
    private LinearModuleItemData c;

    public final class a extends RecyclerView.l {
        final /* synthetic */ MyGameModuleParser a;

        public a(MyGameModuleParser r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            int r6 = r4.getChildAdapterPosition(r3);
            if (com.yy.base.utils.e0.f() == false) goto L7;
            r2.right = com.yy.base.utils.w0.d(10.0f);
            if (r6 != 0) goto L11;
            r2.left = com.yy.base.utils.w0.d(15.0f);
            return;
        L11:
            return;
        L7:
            r2.left = com.yy.base.utils.w0.d(10.0f);
            if (r6 != 0) goto L13;
            r2.right = com.yy.base.utils.w0.d(15.0f);
            return;
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(com.yy.hiyo.gamelist.base.service.mygame.a.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
        }
    }

    public MyGameModuleParser(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
        this.b = new com.yy.base.event.kvo.helper.a(this);
        ServiceManagerProxy.b(new b(new AnonymousClass1(this)));
    }

    public static /* synthetic */ void f(MyGameModuleParser r0, List r1) {
        l(r0, r1);
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a g(MyGameModuleParser r0) {
        return r0.b;
    }

    private final List<MyGameItemData> h(List<com.yy.hiyo.gamelist.base.service.mygame.b> r7) {
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r0 == null) goto L7;
        com.yy.appbase.safelivedata.a<Map<Long, GameItemStatic>> r1 = r0.getOriginGameStatic();
        if (r1 == null) goto L7;
        Map<Long, GameItemStatic> r2 = r1.f();
    L8:
        if (r2 != null) goto L10;
        r2 = kotlin.collections.j0.h();
    L10:
        ArrayList r3 = new ArrayList(r2.size());
        Iterator<Map.Entry<Long, GameItemStatic>> r4 = r2.entrySet().iterator();
    L12:
        if (r4.hasNext() == false) goto L14;
        Map.Entry<Long, GameItemStatic> r5 = r4.next();
        r3.add(kotlin.o.a(r5.getValue().GID, r5.getValue()));
        goto L12
    L14:
        Map r6 = kotlin.collections.j0.t(r3);
        ArrayList r8 = new ArrayList();
        Iterator r9 = kotlin.collections.r.U0(r7).iterator();
        int r10 = 0;
    L16:
        if (r9.hasNext() == false) goto L24;
        int r11 = r10 + 1;
        com.yy.hiyo.gamelist.base.service.mygame.b r12 = (com.yy.hiyo.gamelist.base.service.mygame.b) r9.next();
        LinearModuleItemData r13 = this.c;
        if (r13 == null) goto L20;
        int r14 = r13.maxColumn;
    L21:
        if (r10 >= r14) goto L22;
        r8.add(k(r12, (GameItemStatic) r6.get(r12.a().gid), r10));
        r10 = r11;
        goto L16
    L22:
        return r8;
    L20:
        r14 = 20;
        goto L21
    L24:
        return r8;
    L7:
        r2 = null;
        goto L8
    }

    private final String i(String r5, String... r6) {
        if (com.yy.base.utils.r.e(r5) == true) goto L5;
        String r1 = p1.h(r5);
        Intrinsics.checkNotNullExpressionValue(r1, "{\n            StringUtil…eNotNull(value)\n        }");
        return r1;
    L5:
        int r0 = 0;
        if (r6.length != 0) goto L8;
        boolean r7 = true;
    L10:
        if ((!r7) == false) goto L20;
        int r8 = r6.length;
    L12:
        if (r0 >= r8) goto L21;
        String r2 = r6[r0];
        if (com.yy.base.utils.r.e(r2) == false) goto L15;
        r0 = r0 + 1;
        goto L12
    L15:
        return r2;
    L21:
        return "";
    L20:
        return "";
    L8:
        r7 = false;
        goto L10
    }

    private final boolean j(List<MyGameItemData> r2) {
        if (r2.size() <= 5) goto L5;
        return true;
    L5:
        return false;
    }

    private final MyGameItemData k(com.yy.hiyo.gamelist.base.service.mygame.b r9, GameItemStatic r10, int r11) {
        MyGameItemData r0 = new MyGameItemData();
        r0.setFavourite(r9.b());
        r0.itemId = r9.a().gid;
        r0.dataType = 2;
        r0.contentId = r9.a().gid;
        if (r10 == null) goto L6;
        String r3 = r10.SURL;
        Intrinsics.checkNotNullExpressionValue(r3, "itemStatic.SURL");
        String r6 = r10.RURL;
        Intrinsics.checkNotNullExpressionValue(r6, "itemStatic.RURL");
        r0.squareCover = i(r3, new String[]{r6});
        String r4 = r10.RURL;
        Intrinsics.checkNotNullExpressionValue(r4, "itemStatic.RURL");
        String r7 = r10.SURL;
        Intrinsics.checkNotNullExpressionValue(r7, "itemStatic.SURL");
        r0.rectangleCover = i(r4, new String[]{r7});
        String r12 = r10.BColor;
    L5:
        r0.bgColor = com.yy.base.utils.i.b(r12);
        r0.title = r9.a().getGname();
        r0.moduleData = this.c;
        r0.jumpUri = r9.a().getJumpUri();
        r0.itemIndex = r11 + 1;
        return r0;
    L6:
        String r13 = r9.a().getIconUrl();
        Intrinsics.checkNotNullExpressionValue(r13, "bean.gameInfo.iconUrl");
        String[] r5 = new String[1];
        String r8 = r9.a().getImIconUrl();
        if (r8 != null) goto L9;
        r8 = "";
    L9:
        r5[0] = r8;
        String r14 = i(r13, r5);
        r0.squareCover = r14;
        r0.rectangleCover = r14;
        r12 = "#FFFFFF";
        goto L5
    }

    private static final void l(MyGameModuleParser r2, List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$itemList");
        LinearModuleItemData r0 = r2.c;
        if (r0 == null) goto L6;
        r0.itemList.clear();
        r0.itemList.addAll(r3);
        r0.hasMore = r2.j(r3);
        r0.showModule = !r3.isEmpty();
        r0.notifyItemDataChange();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r2, @NotNull TabStatic r3, @NotNull Tab r4) {
        Intrinsics.checkNotNullParameter(r2, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        Intrinsics.checkNotNullParameter(r4, "tab");
        LinearModuleItemData r5 = new LinearModuleItemData();
        r5.itemDecoration = new a(this);
        d().b(r5, r3, r4);
        com.yy.hiyo.gamelist.base.service.mygame.a r6 = (com.yy.hiyo.gamelist.base.service.mygame.a) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.mygame.a.class);
        if (r6 == null) goto L8;
        List<MyGameItemData> r7 = h(r6.a().getMyGames());
        if ((!r7.isEmpty()) == false) goto L7;
        r5.itemList.addAll(r7);
    L7:
        r5.hasMore = j(r7);
    L8:
        this.c = r5;
        return r5;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        if (r3.TabType != TabTypeEnum.TabTypeMyGame) goto L5;
        return true;
    L5:
        return false;
    }

    @KvoMethodAnnotation(name = "myGames", sourceClass = MyGameModuleData.class)
    public final void updateMyGames(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.list.a r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 == null) goto L6;
        final List<MyGameItemData> r4 = h(r3);
        com.yy.base.taskexecutor.u.W(new n0(this, r4));
        return;
    }
}
