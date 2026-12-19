package com.yy.hiyo.channel.component.familyparty.panel.widget;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.component.familyparty.panel.adapter.RoomListAdapter;
import com.yy.hiyo.channel.databinding.b0;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.familyparty.FamilyInfo;
import net.ihago.money.api.familyparty.FamilyPartyConfigRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyPartyActivityConfigureLayout extends YYConstraintLayout {

    @NotNull
    private static final a j = null;

    @NotNull
    private final b0 d;

    @Nullable
    private RoomListAdapter f;
    private boolean g;

    @Nullable
    private b h;

    @Nullable
    private com.yy.hiyo.channel.component.familyparty.panel.a i;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(@NotNull com.yy.hiyo.channel.component.familyparty.panel.a r1);
    }

    public static final class c implements Function2<Long, Long, Unit> {
        final /* synthetic */ FamilyPartyActivityConfigureLayout a;

        c(FamilyPartyActivityConfigureLayout r1) {
            this.a = r1;
        }

        public void a(long r2, long r4) {
            com.yy.hiyo.channel.component.familyparty.panel.a r0 = this.a.getMConfigureInfo();
            if (r0 == null) goto L6;
            r0.n(r2);
        L6:
            com.yy.hiyo.channel.component.familyparty.panel.a r3 = this.a.getMConfigureInfo();
            if (r3 == null) goto L10;
            r3.k(r4);
        L10:
            FamilyPartyActivityConfigureLayout.u3(this.a);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Long r3, Long r4) {
            a(r3.longValue(), r4.longValue());
            return Unit.a;
        }
    }

    public static final class d extends com.yy.appbase.callback.j {
        final /* synthetic */ FamilyPartyActivityConfigureLayout a;

        d(FamilyPartyActivityConfigureLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.j, android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r3) {
            com.yy.hiyo.channel.component.familyparty.panel.a r4 = this.a.getMConfigureInfo();
            if (r4 == null) goto L6;
            r4.o(FamilyPartyActivityConfigureLayout.v3(this.a).d.getText().toString());
        L6:
            com.yy.hiyo.channel.component.familyparty.panel.a r5 = this.a.getMConfigureInfo();
            if (r5 == null) goto L10;
            r5.j(FamilyPartyActivityConfigureLayout.v3(this.a).c.getText().toString());
        L10:
            FamilyPartyActivityConfigureLayout.u3(this.a);
            YYTextView r6 = FamilyPartyActivityConfigureLayout.v3(this.a).m;
            StringBuilder r0 = new StringBuilder();
            com.yy.hiyo.channel.component.familyparty.panel.a r1 = this.a.getMConfigureInfo();
            if (r1 == null) goto L15;
            String r2 = r1.b();
            if (r2 == null) goto L15;
            int r7 = r2.length();
        L16:
            r0.append(r7);
            r0.append("/150");
            r6.setText(r0.toString());
            return;
        L15:
            r7 = 0;
            goto L16
        }

        @Override // com.yy.appbase.callback.j, android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r4, int r5, int r6, int r7) {
            if (FamilyPartyActivityConfigureLayout.v3(this.a).d.isFocused() == false) goto L12;
            Editable r8 = FamilyPartyActivityConfigureLayout.v3(this.a).d.getText();
            if (r8 == null) goto L7;
            int r9 = r8.length();
        L9:
            if (r9 <= 24) goto L12;
            YYEditText r10 = FamilyPartyActivityConfigureLayout.v3(this.a).d;
            String r2 = String.valueOf(r4).substring(0, 24);
            Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String…ing(startIndex, endIndex)");
            r10.setText(r2);
            FamilyPartyActivityConfigureLayout.v3(this.a).d.setSelection(24);
            ToastUtils.m(this.a.getContext(), R.string.tips_family_party_content_over_length, 0);
            goto L12
        L7:
            r9 = 0;
        L12:
            if (FamilyPartyActivityConfigureLayout.v3(this.a).c.isFocused() == false) goto L21;
            Editable r11 = FamilyPartyActivityConfigureLayout.v3(this.a).c.getText();
            if (r11 == null) goto L16;
            int r12 = r11.length();
        L18:
            if (r12 <= 150) goto L22;
            YYEditText r13 = FamilyPartyActivityConfigureLayout.v3(this.a).c;
            String r14 = String.valueOf(r4).substring(0, 150);
            Intrinsics.checkNotNullExpressionValue(r14, "this as java.lang.String…ing(startIndex, endIndex)");
            r13.setText(r14);
            FamilyPartyActivityConfigureLayout.v3(this.a).c.setSelection(150);
            ToastUtils.m(this.a.getContext(), R.string.tips_family_party_content_over_length, 0);
            return;
        L22:
            return;
        L16:
            r12 = 0;
            goto L18
        }
    }

    static {
        j = new a(null);
    }

    public FamilyPartyActivityConfigureLayout(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        b0 r7 = b0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r7;
        y3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = b0.b(r8, this);
        goto L7
    }

    public FamilyPartyActivityConfigureLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        b0 r7 = b0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r7;
        y3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = b0.b(r8, this);
        goto L7
    }

    private static final void B3(FamilyPartyActivityConfigureLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.D3();
    }

    private static final void C3(FamilyPartyActivityConfigureLayout r0, BaseQuickAdapter r1, View r2, int r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        RoomListAdapter r4 = r0.f;
        if (r4 == null) goto L6;
        r4.s(r3);
    L6:
        com.yy.hiyo.channel.component.familyparty.panel.a r5 = r0.i;
        if (r5 == null) goto L14;
        RoomListAdapter r6 = r0.f;
        if (r6 == null) goto L12;
        MyJoinChannelItem r7 = r6.getItem(r3);
    L13:
        r5.m(r7);
        goto L14
    L12:
        r7 = null;
    L14:
        r0.w3();
    }

    private final void D3() {
        com.yy.hiyo.channel.component.familyparty.panel.a r0 = this.i;
        if (r0 == null) goto L8;
        b r1 = this.h;
        if (r1 == null) goto L9;
        r1.a(r0);
        return;
    L9:
        return;
    }

    private final void H3() {
        boolean r0 = !this.g;
        this.g = r0;
        com.yy.hiyo.channel.component.familyparty.panel.a r1 = this.i;
        if (r1 == null) goto L6;
        r1.l(r0);
    L6:
        YYImageView r2 = this.d.f;
        if (this.g == false) goto L9;
        int r3 = R.drawable.family_party_activity_configure_notify_all_switch_c;
    L10:
        r2.setImageResource(r3);
        com.yy.hiyo.channel.base.service.familypartyactivity.b.a.b(this.g);
        return;
    L9:
        r3 = R.drawable.family_party_activity_configure_notify_all_switch_n;
        goto L10
    }

    public static /* synthetic */ void r3(FamilyPartyActivityConfigureLayout r0, View r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void s3(FamilyPartyActivityConfigureLayout r0, View r1) {
        B3(r0, r1);
    }

    public static /* synthetic */ void t3(FamilyPartyActivityConfigureLayout r0, BaseQuickAdapter r1, View r2, int r3) {
        C3(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void u3(FamilyPartyActivityConfigureLayout r0) {
        r0.w3();
    }

    public static final /* synthetic */ b0 v3(FamilyPartyActivityConfigureLayout r0) {
        return r0.d;
    }

    private final void w3() {
        YYTextView r0 = this.d.l;
        com.yy.hiyo.channel.component.familyparty.panel.a r1 = this.i;
        boolean r2 = true;
        if (r1 != null) goto L5;
    L7:
        r2 = false;
    L8:
        r0.setEnabled(r2);
        return;
    L5:
        if (r1.h() != true) goto L7;
        goto L7
    }

    private final void y3() {
        this.d.f.setOnClickListener(new com.yy.hiyo.channel.component.familyparty.panel.widget.a(this));
        this.d.l.setOnClickListener(new com.yy.hiyo.channel.component.familyparty.panel.widget.b(this));
        this.d.k.setLayoutManager(new LinearLayoutManager(getContext()));
        RoomListAdapter r0 = new RoomListAdapter();
        this.f = r0;
        r0.setOnItemClickListener(new com.yy.hiyo.channel.component.familyparty.panel.widget.c(this));
        this.d.k.setAdapter(this.f);
        this.d.m.setText("0/150");
        d r1 = new d(this);
        this.d.d.addTextChangedListener(r1);
        this.d.c.addTextChangedListener(r1);
        this.d.j.setTimeSettingListener(new c(this));
        this.d.m.setText("0/150");
    }

    private static final void z3(FamilyPartyActivityConfigureLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.H3();
    }

    public final void J3(@Nullable ArrayList<MyJoinChannelItem> r13, @NotNull e0 r14, @Nullable FamilyPartyConfigRes r15) {
        Intrinsics.checkNotNullParameter(r14, "channel");
        k.Y(this);
        RoomListAdapter r0 = this.f;
        if (r0 == null) goto L5;
        r0.setNewData(r13);
    L5:
        if (r13 != null) goto L7;
    L10:
        boolean r16 = true;
    L12:
        if (r16 == false) goto L14;
        YYImageView r17 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.mIvEmptyRoom");
        k.Y(r17);
        View r18 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.mRvRoomList");
    L15:
        k.E(r18);
        if (this.i != null) goto L27;
        z r19 = r14.E3().y6();
        String r110 = null;
        if (r19 == null) goto L20;
        String r1 = r19.d();
    L21:
        if (r19 == null) goto L23;
        String r2 = r19.a();
    L24:
        if (r19 == null) goto L26;
        r110 = r19.h();
    L26:
        com.yy.hiyo.channel.component.familyparty.panel.a r111 = new com.yy.hiyo.channel.component.familyparty.panel.a(new FamilyInfo(r1, r2, r110), null, null, null, 0, 0, false, 126, null);
        this.i = r111;
        r111.i(r15);
        goto L27
    L23:
        r2 = null;
        goto L24
    L20:
        r1 = null;
    L27:
        this.d.d.requestFocus();
        return;
    L14:
        YYRecyclerView r112 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r112, "binding.mRvRoomList");
        k.Y(r112);
        r18 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.mIvEmptyRoom");
        goto L15
    L7:
        if (r13.isEmpty() == true) goto L10;
        r16 = false;
        goto L12
    }

    @Nullable
    public final com.yy.hiyo.channel.component.familyparty.panel.a getMConfigureInfo() {
        return this.i;
    }

    @Nullable
    public final b getMConfigureListener() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hide() {
        this.i = null;
        this.d.m.setText("");
        this.d.d.setText("");
        this.d.c.setText("");
        this.d.j.K();
        RoomListAdapter r0 = this.f;
        if (r0 == null) goto L6;
        r0.s(-1);
    L6:
        RoomListAdapter r1 = this.f;
        if (r1 == null) goto L9;
        r1.notifyDataSetChanged();
    L9:
        this.g = false;
        this.d.f.setImageResource(R.drawable.family_party_activity_configure_notify_all_switch_n);
    }

    public final void setMConfigureInfo(@Nullable com.yy.hiyo.channel.component.familyparty.panel.a r1) {
        this.i = r1;
    }

    public final void setMConfigureListener(@Nullable b r1) {
        this.h = r1;
    }
}
