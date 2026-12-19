package com.yy.hiyo.gamelist.home.data.parse;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.gameevaluate.GameEvaluateItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class y extends e {

    @NotNull
    private static final a b = null;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public final class b extends RecyclerView.l {
        final /* synthetic */ y a;

        public b(y r1) {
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
            r2.right = com.yy.base.utils.w0.d(10.0f);
            if (r6 != 0) goto L6;
            r2.left = com.yy.base.utils.w0.d(15.0f);
            return;
        }
    }

    static {
        b = new a(null);
    }

    public y(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r7, @NotNull TabStatic r8, @NotNull Tab r9) {
        Intrinsics.checkNotNullParameter(r7, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r8, "tabStatic");
        Intrinsics.checkNotNullParameter(r9, "tab");
        LinearModuleItemData r0 = new LinearModuleItemData();
        r0.itemDecoration = new b(this);
        d().b(r0, r8, r9);
        List<AItemData> r10 = r0.itemList;
        List<Item> r11 = r9.Items;
        if (r11 != null) goto L5;
        r11 = kotlin.collections.r.m();
    L5:
        ArrayList r1 = new ArrayList();
        Iterator<T> r12 = r11.iterator();
    L7:
        if (r12.hasNext() == false) goto L9;
        Item r2 = (Item) r12.next();
        GameEvaluateItemData r3 = new GameEvaluateItemData();
        r3.moduleData = r0;
        r3.itemId = r2.ItemID;
        r3.contentId = r2.ContentId;
        f.b(this, r3, r7.get(r2.Game.ID), r2.Game.Dynamic);
        String r4 = r2.Game.gameEvaluateRec.topImg;
        Intrinsics.checkNotNullExpressionValue(r4, "item.Game.gameEvaluateRec.topImg");
        r3.setTopImage(r4);
        Long r5 = r2.Game.gameEvaluateRec.gameEvaluate.uid;
        Intrinsics.checkNotNullExpressionValue(r5, "item.Game.gameEvaluateRec.gameEvaluate.uid");
        r3.setUid(r5.longValue());
        String r6 = r2.Game.gameEvaluateRec.gameEvaluate.avatar;
        Intrinsics.checkNotNullExpressionValue(r6, "item.Game.gameEvaluateRec.gameEvaluate.avatar");
        r3.setUserAvatar(r6);
        String r13 = r2.Game.gameEvaluateRec.gameEvaluate.name;
        Intrinsics.checkNotNullExpressionValue(r13, "item.Game.gameEvaluateRec.gameEvaluate.name");
        r3.setUserName(r13);
        String r14 = r2.Game.gameEvaluateRec.gameEvaluate.score;
        Intrinsics.checkNotNullExpressionValue(r14, "item.Game.gameEvaluateRec.gameEvaluate.score");
        r3.setScore(r14);
        String r15 = r2.Game.gameEvaluateRec.gameEvaluate.comment;
        Intrinsics.checkNotNullExpressionValue(r15, "item.Game.gameEvaluateRec.gameEvaluate.comment");
        r3.setComment(r15);
        r1.add(r3);
        goto L7
    L9:
        r10.addAll(r1);
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        if (r3.TabType != TabTypeEnum.TabGameEvaluateRec) goto L5;
        return true;
    L5:
        return false;
    }
}
