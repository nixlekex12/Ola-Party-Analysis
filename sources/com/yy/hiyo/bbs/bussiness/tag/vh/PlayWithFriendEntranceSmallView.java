package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.bbs.bussiness.tag.vh.widget.BbsRotateListView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PlayWithFriendEntranceSmallView extends YYConstraintLayout {

    @NotNull
    private final List<com.yy.hiyo.mixmodule.base.discover.b> d;

    @Nullable
    private BbsRotateListView f;

    public PlayWithFriendEntranceSmallView(@Nullable Context r2, @Nullable AttributeSet r3) {
        super(r2, r3);
        com.yy.hiyo.mixmodule.base.discover.b r4 = new com.yy.hiyo.mixmodule.base.discover.b();
        r4.c = R.drawable.ico_share_whatsapp;
        Unit r0 = Unit.a;
        com.yy.hiyo.mixmodule.base.discover.b r5 = new com.yy.hiyo.mixmodule.base.discover.b();
        r5.c = R.drawable.ico_share_facebook;
        com.yy.hiyo.mixmodule.base.discover.b r6 = new com.yy.hiyo.mixmodule.base.discover.b();
        r6.c = R.drawable.ico_share_line;
        this.d = kotlin.collections.r.p(new com.yy.hiyo.mixmodule.base.discover.b[]{r4, r5, r6});
        View.inflate(getContext(), R.layout.item_play_with_friends_small_entry, this);
        this.f = (BbsRotateListView) findViewById(R.id.card_recommend_list);
        setOnClickListener(new o3(this));
    }

    public PlayWithFriendEntranceSmallView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        com.yy.hiyo.mixmodule.base.discover.b r4 = new com.yy.hiyo.mixmodule.base.discover.b();
        r4.c = R.drawable.ico_share_whatsapp;
        Unit r5 = Unit.a;
        com.yy.hiyo.mixmodule.base.discover.b r6 = new com.yy.hiyo.mixmodule.base.discover.b();
        r6.c = R.drawable.ico_share_facebook;
        com.yy.hiyo.mixmodule.base.discover.b r7 = new com.yy.hiyo.mixmodule.base.discover.b();
        r7.c = R.drawable.ico_share_line;
        this.d = kotlin.collections.r.p(new com.yy.hiyo.mixmodule.base.discover.b[]{r4, r6, r7});
        View.inflate(getContext(), R.layout.item_play_with_friends_small_entry, this);
        this.f = (BbsRotateListView) findViewById(R.id.card_recommend_list);
        setOnClickListener(new o3(this));
    }

    public static /* synthetic */ void r3(PlayWithFriendEntranceSmallView r0, View r1) {
        t3(r0, r1);
    }

    public static /* synthetic */ void s3(PlayWithFriendEntranceSmallView r0) {
        u3(r0);
    }

    private static final void t3(PlayWithFriendEntranceSmallView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.framework.core.v.r().i(com.yy.hiyo.im.m.k);
        r1.v3();
    }

    private static final void u3(PlayWithFriendEntranceSmallView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        BbsRotateListView r0 = r2.f;
        if (r0 == null) goto L5;
        r0.setCanAnim(true);
    L5:
        BbsRotateListView r1 = r2.f;
        if (r1 == null) goto L8;
        r1.M(r2.d);
    L8:
        BbsRotateListView r3 = r2.f;
        if (r3 == null) goto L12;
        r3.setItemCount(r2.d.size());
        return;
    }

    private final void v3() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129082").p("function_id", "today_play_with_friends_click").p("play_with_friends_source", "2"));
    }

    private final void w3() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129082").p("function_id", "today_play_with_friends_show").p("play_with_friends_source", "2"));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.base.taskexecutor.u.X(new p3(this), 1000);
        w3();
    }
}
