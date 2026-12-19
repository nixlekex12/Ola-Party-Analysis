package com.yy.hiyo.gamelist.home.adapter.item.room;

import com.yy.hiyo.gamelist.home.adapter.decoration.LinearModuleDecoration;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.data.parse.j0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.ItemChannelClientEnt;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class RoomCategoryModuleParser extends com.yy.hiyo.gamelist.home.data.parse.a {

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Tab a;
        final /* synthetic */ RoomCategoryModuleParser b;
        final /* synthetic */ TabStatic c;

        public a(Tab r1, RoomCategoryModuleParser r2, TabStatic r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            HashMap r0 = new HashMap();
            ArrayList r1 = new ArrayList(this.a.Items.size());
            Iterator<Item> r2 = this.a.Items.iterator();
            int r4 = 0;
        L4:
            if (r2.hasNext() == false) goto L15;
            Item r5 = r2.next();
            ItemChannelClientEnt r6 = r5.ChannelClientEnt;
            if (r6 == null) goto L4;
            if (r6.__isDefaultInstance() == true) goto L4;
            Integer r7 = r6.channelInfo.ChanTagID;
            if (r7 == null) goto L14;
            if (r7.intValue() == 0) goto L4;
        L14:
            RoomCategoryPartData r8 = new RoomCategoryPartData();
            r8.row = 1;
            r8.orientation = 0;
            r8.itemDecoration = new LinearModuleDecoration(r8);
            Integer r9 = r6.channelInfo.ChanTagID;
            Intrinsics.checkNotNullExpressionValue(r9, "clientEnt.channelInfo.ChanTagID");
            r8.setCategory(r9.intValue());
            r8.title = r6.itemClientEnt.Name;
            r8.moduleData = RoomCategoryModuleParser.f(this.b);
            Tab r10 = this.a;
            r8.moduleId = r10.ModelID;
            r8.moduleToken = r10.ModelToken;
            Long r11 = r10.TID;
            Intrinsics.checkNotNullExpressionValue(r11, "tab.TID");
            r8.tabId = r11.longValue();
            r8.contentId = r5.ContentId;
            r8.itemId = r5.ItemID;
            r8.moduleRow = r4;
            r8.moduleColumn = 0;
            r0.put(Integer.valueOf(r8.getCategory()), r8);
            r1.add(Integer.valueOf(r8.getCategory()));
            r4 = r4 + 1;
            goto L4
        L15:
            RoomCategoryModuleData r3 = RoomCategoryModuleParser.f(this.b);
            r3.row = r0.size();
            RoomCategoryModuleParser.f(this.b).setMaxCount((int) this.c.MaxColumn.longValue());
            List<Integer> r12 = RoomCategoryModuleParser.f(this.b).getCategoryList();
            RoomCategoryModuleParser.f(this.b).setCategoryMap(r0);
            RoomCategoryModuleParser.f(this.b).setCategoryList(r1);
            if (Intrinsics.c(r12, r1) == true) goto L29;
            RoomCategoryModuleParser.e(this.b).g(RoomCategoryModuleParser.f(this.b));
            return;
        }
    }

    public RoomCategoryModuleParser(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
        this.b = kotlin.k.b(RoomCategoryModuleParser$mModuleData$2.INSTANCE);
        this.c = kotlin.k.b(RoomCategoryModuleParser$mDataCenter$2.INSTANCE);
    }

    public static final /* synthetic */ o e(RoomCategoryModuleParser r0) {
        return r0.g();
    }

    public static final /* synthetic */ RoomCategoryModuleData f(RoomCategoryModuleParser r0) {
        return r0.h();
    }

    private final o g() {
        return (o) this.c.getValue();
    }

    private final RoomCategoryModuleData h() {
        return (RoomCategoryModuleData) this.b.getValue();
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, com.yy.hiyo.gamelist.home.data.t> r3, @NotNull TabStatic r4, @NotNull Tab r5) {
        Intrinsics.checkNotNullParameter(r3, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r4, "tabStatic");
        Intrinsics.checkNotNullParameter(r5, "tab");
        com.yy.base.taskexecutor.u.X(new a(r5, this, r4), 0);
        d().b(h(), r4, r5);
        return h();
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r4, @NotNull TabStatic r5) {
        Intrinsics.checkNotNullParameter(r4, "tab");
        Intrinsics.checkNotNullParameter(r5, "tabStatic");
        if (r5.TabType != TabTypeEnum.TabChannelClientEntrance) goto L10;
        Long r6 = r5.UIType;
        long r0 = TabUIType.TabUITypeChannelClassifyTilingSlider.getValue();
        if (r6 == null) goto L10;
        if (r6.longValue() != r0) goto L10;
        return true;
    L10:
        return false;
    }
}
