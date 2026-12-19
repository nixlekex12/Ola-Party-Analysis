package com.yy.hiyo.festival.screen.setting;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.utils.a0;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.plugins.festival.databinding.l;
import com.yy.hiyo.festival.base.ScreenData;
import com.yy.hiyo.festival.f;
import com.yy.hiyo.festival.screen.room.ScreenBgView;
import com.yy.hiyo.festival.screen.setting.predefined.PredefinedBean;
import com.yy.hiyo.festival.screen.setting.text.TextColorBean;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.room.srv.celebration.GetRoomBackgroundListRes;
import net.ihago.room.srv.celebration.GetRoomPrivilegeConfReq;
import net.ihago.room.srv.celebration.GetRoomPrivilegeConfRes;
import net.ihago.room.srv.celebration.PreSetBackgroundInfo;
import net.ihago.room.srv.celebration.RoomConf;
import net.ihago.room.srv.celebration.SetRoomConfReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ScreenSettingWindow extends LifecycleWindow2 implements com.yy.appbase.room.b {

    @NotNull
    private final com.yy.hiyo.festival.base.b f;

    @Nullable
    private final com.yy.hiyo.festival.screen.setting.a g;

    @NotNull
    private final l h;

    @NotNull
    private final com.yy.hiyo.festival.base.a i;

    @NotNull
    private final ScreenData j;

    @NotNull
    private ScreenData k;

    @NotNull
    private final com.yy.base.event.kvo.helper.a l;

    @NotNull
    private final List<PredefinedBean> m;

    @NotNull
    private final j n;

    public static final class a implements com.yy.appbase.callback.b<GetRoomBackgroundListRes> {
        final /* synthetic */ ScreenSettingWindow a;

        a(ScreenSettingWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetRoomBackgroundListRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.w("ScreenSettingWindow_TAG", "requestScreenSetting fail code: " + r1, new Object[0]);
        }

        public void a(@Nullable GetRoomBackgroundListRes r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            if (r4 == null) goto L6;
            ScreenSettingWindow r6 = this.a;
            ScreenSettingWindow.bd(r6, ScreenSettingWindow.Oc(r6).copy());
            ScreenBgView r0 = ScreenSettingWindow.Ic(r6).i;
            String r1 = r4.basic_layout_url.basic_layout_url;
            Intrinsics.checkNotNullExpressionValue(r1, "it.basic_layout_url.basic_layout_url");
            r0.gc(r1);
            ScreenSettingWindow.Ic(r6).j.r3(ScreenSettingWindow.Mc(r6));
            ScreenSettingWindow.Kc(r6).a();
            ScreenSettingWindow.Kc(r6).d(ScreenSettingWindow.Mc(r6));
            ScreenSettingWindow.dd(r6, r4);
            ScreenSettingWindow.cd(r6, r4);
            ScreenSettingWindow.ad(r6, r4);
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements TextWatcher {
        final /* synthetic */ ScreenSettingWindow a;

        public b(ScreenSettingWindow r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r2) {
            ScreenSettingWindow.Mc(this.a).setText(String.valueOf(r2));
            ScreenSettingWindow.Ec(this.a);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    public ScreenSettingWindow(@NotNull com.yy.hiyo.festival.base.b r6, @Nullable final Context r7, @Nullable com.yy.hiyo.festival.screen.setting.a r8) {
        Intrinsics.checkNotNullParameter(r6, "openParam");
        super(r7, r8, "ScreenSettingWindow");
        this.f = r6;
        this.g = r8;
        ViewGroup r9 = getBaseLayer();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        boolean r1 = true;
        LayoutInflater r3 = LayoutInflater.from(r10);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r4 = true;
    L7:
        l r11 = l.c(r3, r9, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…tingPageBinding::inflate)");
        this.h = r11;
        com.yy.hiyo.festival.base.a r12 = (com.yy.hiyo.festival.base.a) ServiceManagerProxy.getService(com.yy.hiyo.festival.base.a.class);
        this.i = r12;
        ScreenData r13 = r12.M();
        this.j = r13;
        this.k = r13;
        com.yy.base.event.kvo.helper.a r0 = new com.yy.base.event.kvo.helper.a(this);
        this.l = r0;
        this.m = new ArrayList();
        this.n = k.b(new ScreenSettingWindow$dialogManager$2(r7));
        r11.j.r3(r13);
        r0.d(r13);
        r11.i.gc(r13.getBgRoom());
        r11.j.setTextVisible(false);
        YYEditText r14 = r11.c;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.editTips");
        r14.addTextChangedListener(new b(this));
        r11.f.setOnClickListener(new c(this, r7));
        r11.h.setOnClickListener(new d(this));
        gd();
        r11.b.setParams(this.f);
        r11.k.setParams(this.f);
        pd();
        f.a.c(this.f.a());
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r15 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        if (r9 != null) goto L14;
        r1 = false;
    L14:
        r11 = l.c(r15, r9, r1);
        goto L15
    }

    public static /* synthetic */ void Ac(ScreenSettingWindow r0, View r1) {
        Cc(r0, r1);
    }

    private static final void Bc(ScreenSettingWindow r1, Context r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h.c.requestFocus();
        YYEditText r4 = r1.h.c;
        r4.setSelection(r4.getText().length());
        a0.d(r2, r1.h.c);
    }

    private static final void Cc(ScreenSettingWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.qd();
    }

    public static final /* synthetic */ void Ec(ScreenSettingWindow r0) {
        r0.gd();
    }

    public static final /* synthetic */ void Fc(ScreenSettingWindow r0) {
        r0.hd();
    }

    public static final /* synthetic */ l Ic(ScreenSettingWindow r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.hiyo.festival.screen.setting.a Jc(ScreenSettingWindow r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a Kc(ScreenSettingWindow r0) {
        return r0.l;
    }

    public static final /* synthetic */ ScreenData Mc(ScreenSettingWindow r0) {
        return r0.k;
    }

    public static final /* synthetic */ com.yy.hiyo.festival.base.b Nc(ScreenSettingWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ ScreenData Oc(ScreenSettingWindow r0) {
        return r0.j;
    }

    public static final /* synthetic */ List Sc(ScreenSettingWindow r0) {
        return r0.m;
    }

    public static final /* synthetic */ com.yy.hiyo.festival.base.a Tc(ScreenSettingWindow r0) {
        return r0.i;
    }

    public static final /* synthetic */ void Uc(ScreenSettingWindow r0, boolean r1) {
        r0.kd(r1);
    }

    public static final /* synthetic */ void Vc(ScreenSettingWindow r0) {
        r0.od();
    }

    public static final /* synthetic */ void Yc(ScreenSettingWindow r0) {
        r0.pd();
    }

    public static final /* synthetic */ void ad(ScreenSettingWindow r0, GetRoomBackgroundListRes r1) {
        r0.setCustomBg(r1);
    }

    public static final /* synthetic */ void bd(ScreenSettingWindow r0, ScreenData r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void cd(ScreenSettingWindow r0, GetRoomBackgroundListRes r1) {
        r0.setPredefinedData(r1);
    }

    public static final /* synthetic */ void dd(ScreenSettingWindow r0, GetRoomBackgroundListRes r1) {
        r0.setTextColor(r1);
    }

    public static final /* synthetic */ void ed(ScreenSettingWindow r0) {
        r0.rd();
    }

    private final void gd() {
        this.h.h.setEnabled(!Intrinsics.c(this.k, this.j));
    }

    private final h getDialogManager() {
        return (h) this.n.getValue();
    }

    private final void hd() {
        getDialogManager().a();
    }

    private final void id(final Function1<? super GetRoomPrivilegeConfRes, Unit> r4) {
        net.ihago.room.srv.celebration.a r0 = (net.ihago.room.srv.celebration.a) p0.a.a(net.ihago.room.srv.celebration.a.class);
        GetRoomPrivilegeConfReq r1 = new GetRoomPrivilegeConfReq.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().build()");
        r0.e(r1).d(this.f.a()).a().a(new ScreenSettingWindow$getPrice$1(r4)).a(ScreenSettingWindow$getPrice$2.INSTANCE);
    }

    private final void kd(final boolean r2) {
        id(new ScreenSettingWindow$onClickUnlock$1(this, r2));
        f.a.b(this.f.a());
    }

    private final void od() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.f.a());
        if (r0 == null) goto L6;
        Message r1 = Message.obtain();
        Bundle r2 = new Bundle();
        r2.putString("gid", r0.R2().yf().getPluginId());
        r2.putString("gameId", r0.R2().yf().getPluginId());
        r2.putString("roomId", r0.e());
        r2.putInt("plugin_type", r0.R2().yf().mode);
        r2.putBoolean("is_on_seat", r0.T2().W8());
        r2.putBoolean("crystal_tab", r0.R2().yf().isParty3D());
        r2.putInt("fromType", 1017);
        r2.putInt("recharge_dialog_act_type", 1);
        r1.setData(r2);
        r1.what = com.yy.appbase.a.a;
        v.r().v(r1);
        return;
    }

    private final void pd() {
        this.i.AN(this.f.a(), new a(this));
    }

    private final void qd() {
        RoomConf r0 = new RoomConf.Builder().text("1").bg_type(1).color("1").build();
        RoomConf.Builder r1 = new RoomConf.Builder().text(this.k.getText()).bg_type(Integer.valueOf(this.k.getBgType()));
        StringBuilder r2 = new StringBuilder();
        r2.append('#');
        String r3 = Integer.toHexString(this.k.getTextColor());
        Intrinsics.checkNotNullExpressionValue(r3, "toHexString(modifyData.textColor)");
        String r4 = r3.substring(2);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).substring(startIndex)");
        r2.append(r4);
        RoomConf r5 = r1.color(r2.toString()).build();
        net.ihago.room.srv.celebration.a r6 = (net.ihago.room.srv.celebration.a) p0.a.a(net.ihago.room.srv.celebration.a.class);
        SetRoomConfReq r7 = new SetRoomConfReq.Builder().set_field(r0).field(r5).build();
        Intrinsics.checkNotNullExpressionValue(r7, "Builder()\n              …\n                .build()");
        r6.g(r7).d(this.f.a()).a().a(new ScreenSettingWindow$requestSave$1(this)).a(new ScreenSettingWindow$requestSave$2(this));
    }

    private final void rd() {
        m0 r0 = new m0("", false, false, null);
        getDialogManager().x(r0);
    }

    private final void setCustomBg(GetRoomBackgroundListRes r2) {
        this.h.b.setData(r2);
        this.h.b.setOnSelectedChangeListener(new AnonymousClass1(this));
        this.h.b.setOnBgChangeListener(new AnonymousClass2(this));
        this.h.b.setOnUnlockListener(new AnonymousClass3(this));
    }

    private final void setPredefinedData(GetRoomBackgroundListRes r7) {
        this.m.clear();
        List<PreSetBackgroundInfo> r0 = r7.pre_set_bg_list;
        Intrinsics.checkNotNullExpressionValue(r0, "it.pre_set_bg_list");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        PreSetBackgroundInfo r2 = (PreSetBackgroundInfo) r1.next();
        List<PredefinedBean> r3 = this.m;
        PredefinedBean r4 = new PredefinedBean();
        r4.setSelected(Intrinsics.c(r7.current_bg_type, r2.bg_type));
        String r5 = r2.url;
        Intrinsics.checkNotNullExpressionValue(r5, "bgInfo.url");
        r4.setImgBg(r5);
        String r6 = r2.pre_set_word;
        Intrinsics.checkNotNullExpressionValue(r6, "bgInfo.pre_set_word");
        r4.setText(r6);
        Integer r8 = r2.bg_type;
        Intrinsics.checkNotNullExpressionValue(r8, "bgInfo.bg_type");
        r4.setBgType(r8.intValue());
        r3.add(r4);
        goto L4
    L6:
        this.h.g.setData(this.m);
        this.h.g.setOnSelectedChangeListener(new C40272(this));
    }

    private final void setTextColor(GetRoomBackgroundListRes r9) {
        ArrayList r0 = new ArrayList();
        boolean r1 = com.yy.hiyo.festival.screen.extension.a.a(r9);
        List<String> r2 = r9.text_color.free_word_colors;
        Intrinsics.checkNotNullExpressionValue(r2, "res.text_color.free_word_colors");
        ArrayList r3 = new ArrayList(r.w(r2, 10));
        Iterator<T> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        String r5 = (String) r4.next();
        TextColorBean r6 = new TextColorBean(i.e(r5));
        r6.setLocked(false);
        r6.setSelected(p1.n(r9.text_color.current_word_color, r5));
        r3.add(Boolean.valueOf(r0.add(r6)));
        goto L4
    L6:
        List<String> r7 = r9.text_color.privilege_word_colors;
        Intrinsics.checkNotNullExpressionValue(r7, "res.text_color.privilege_word_colors");
        ArrayList r8 = new ArrayList(r.w(r7, 10));
        Iterator<T> r10 = r7.iterator();
    L8:
        if (r10.hasNext() == false) goto L10;
        String r11 = (String) r10.next();
        TextColorBean r12 = new TextColorBean(i.e(r11));
        r12.setLocked(!r1);
        r12.setSelected(p1.n(r9.text_color.current_word_color, r11));
        r8.add(Boolean.valueOf(r0.add(r12)));
        goto L8
    L10:
        this.h.k.setData(r0);
        this.h.k.setOnSelectedChangeListener(new C40283(this));
        this.h.k.setOnUnlockListener(new AnonymousClass4(this));
    }

    public static /* synthetic */ void xc(ScreenSettingWindow r0, Context r1, View r2) {
        Bc(r0, r1, r2);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        SimpleTitleBar r0 = this.h.l;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.titleBar");
        return r0;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    @KvoMethodAnnotation(name = "kvo_cur_text_content", sourceClass = ScreenData.class)
    public final void updateText(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "kvoEvent");
        Object r4 = r3.n("");
        Intrinsics.checkNotNullExpressionValue(r4, "kvoEvent.caseNewValue(\"\")");
        YYEditText r0 = this.h.c;
        r0.setText((String) r4, TextView.BufferType.NORMAL);
        if (this.h.c.isFocused() == false) goto L6;
        YYEditText r5 = this.h.c;
        r5.setSelection(r5.getText().length());
        return;
    }

    @KvoMethodAnnotation(name = "kvo_cur_text_color", sourceClass = ScreenData.class)
    public final void updateTextColor(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEvent");
        Object r3 = r2.n(-1);
        Intrinsics.checkNotNullExpressionValue(r3, "kvoEvent.caseNewValue(ColorUtils.WHITE)");
        int r4 = ((Number) r3).intValue();
        this.h.c.setTextColor(r4);
    }
}
