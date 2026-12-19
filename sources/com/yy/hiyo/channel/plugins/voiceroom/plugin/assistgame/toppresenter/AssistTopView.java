package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.appbase.abtest.newab.d;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.channel.component.familygroup.FamilyMoreView;
import com.yy.hiyo.channel.component.topbar.TopView;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.e;
import com.yy.hiyo.mvp.base.f;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class AssistTopView extends TopView implements b {
    private final RecycleImageView M;
    private final RecycleImageView N;

    @JvmOverloads
    public AssistTopView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public AssistTopView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.M = (RecycleImageView) findViewById(R.id.assistGameCollapseIv);
        this.N = (RecycleImageView) findViewById(R.id.changeRoomTv);
    }

    public /* synthetic */ AssistTopView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final boolean V3() {
        ABConfig<i> r0 = d.s0;
        if (r0.matchB() == false) goto L5;
    L8:
        return true;
    L5:
        if (r0.matchC() == true) goto L8;
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.b
    public void H1() {
        this.M.setVisibility(0);
        if (V3() == false) goto L7;
        FamilyMoreView r0 = getMoreIv();
        if (r0 == null) goto L11;
        int r1 = R.drawable.ico_top_assist_new_more;
    L10:
        r0.N1(r1);
    L11:
        int r2 = e.a();
        RecycleImageView r3 = this.N;
        if (r3 == null) goto L16;
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        if (r4 == null) goto L16;
        r4.width = r2;
        r4.height = r2;
    L16:
        RecycleImageView r5 = getShareIv();
        if (r5 == null) goto L21;
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        if (r6 == null) goto L21;
        r6.width = r2;
        r6.height = r2;
    L21:
        RecycleImageView r7 = getNoticeIv();
        if (r7 == null) goto L26;
        ViewGroup.LayoutParams r8 = r7.getLayoutParams();
        if (r8 == null) goto L26;
        r8.width = r2;
        r8.height = r2;
    L26:
        RecycleImageView r9 = getSettingIv();
        if (r9 == null) goto L31;
        ViewGroup.LayoutParams r10 = r9.getLayoutParams();
        if (r10 == null) goto L31;
        r10.width = r2;
        r10.height = r2;
    L31:
        FamilyMoreView r11 = getMoreIv();
        if (r11 == null) goto L34;
        r11.w3(r2, r2);
    L34:
        RecycleImageView r12 = this.M;
        if (r12 == null) goto L40;
        ViewGroup.LayoutParams r13 = r12.getLayoutParams();
        if (r13 == null) goto L41;
        r13.height = r2;
        return;
    L41:
        return;
    L40:
        return;
    L7:
        r0 = getMoreIv();
        if (r0 == null) goto L11;
        r1 = R.drawable.ico_top_assist_more;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopView, com.yy.hiyo.channel.component.topbar.g
    public void Y9(boolean r1) {
        super.Y9(false);
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopView
    public int getLayoutId() {
        return R.layout.layout_channel_top_assist_game;
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopView, com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        f.b(this, r1);
    }
}
