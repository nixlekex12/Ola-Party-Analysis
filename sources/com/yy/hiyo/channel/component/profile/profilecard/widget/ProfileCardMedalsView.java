package com.yy.hiyo.channel.component.profile.profilecard.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.MedalsAdapter;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class ProfileCardMedalsView extends YYConstraintLayout {

    @NotNull
    private final RecyclerView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final RecycleImageView h;

    @NotNull
    private MedalsAdapter i;

    @JvmOverloads
    public ProfileCardMedalsView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ProfileCardMedalsView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View.inflate(r2, R.layout.layout_profile_card_medals, this);
        View r5 = findViewById(R.id.rl_medals);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.rl_medals)");
        RecyclerView r6 = (RecyclerView) r5;
        this.d = r6;
        View r7 = findViewById(R.id.tv_medal_count);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.tv_medal_count)");
        this.f = (YYTextView) r7;
        View r8 = findViewById(R.id.tv_medal_title);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.tv_medal_title)");
        this.g = (YYTextView) r8;
        View r9 = findViewById(R.id.iv_right_arrow);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.iv_right_arrow)");
        this.h = (RecycleImageView) r9;
        r6.setLayoutManager(new LinearLayoutManager(r2, 0, false));
        r6.addItemDecoration(new com.yy.hiyo.channel.module.recommend.base.widget.d(w0.d(3.0f)));
        List r10 = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(r10, "emptyList()");
        MedalsAdapter r11 = new MedalsAdapter(r10);
        this.i = r11;
        r6.setAdapter(r11);
    }

    public /* synthetic */ ProfileCardMedalsView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void r3(ProfileCardMedalsView r0, BaseQuickAdapter r1, View r2, int r3) {
        t3(r0, r1, r2, r3);
    }

    private static final void t3(ProfileCardMedalsView r0, BaseQuickAdapter r1, View r2, int r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.callOnClick();
    }

    @NotNull
    protected final MedalsAdapter getMedalsAdapter() {
        return this.i;
    }

    @NotNull
    protected final RecycleImageView getRightArrow() {
        return this.h;
    }

    @NotNull
    protected final RecyclerView getRlMedals() {
        return this.d;
    }

    @NotNull
    protected final YYTextView getTvCount() {
        return this.f;
    }

    @NotNull
    protected final YYTextView getTvTittl() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s3() {
        this.i.setOnItemClickListener(new c(this));
    }

    public final void setClickListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        setOnClickListener(r2);
    }

    protected final void setMedalsAdapter(@NotNull MedalsAdapter r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public void u3(@NotNull List<com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.a> r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "medalUrls");
        MedalsAdapter r6 = new MedalsAdapter(r3);
        this.i = r6;
        this.d.setAdapter(r6);
        this.f.setText(p1.p(x0.k(R.string.tips_medals_count), new Object[]{Integer.valueOf(r4)}));
        s3();
    }
}
