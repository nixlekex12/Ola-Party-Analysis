package com.yy.hiyo.festival.screen;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.callback.b;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.i;
import com.yy.framework.core.v;
import com.yy.hiyo.festival.base.ScreenData;
import com.yy.hiyo.festival.base.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.room.srv.celebration.AuditStatus;
import net.ihago.room.srv.celebration.BGInfo;
import net.ihago.room.srv.celebration.BGType;
import net.ihago.room.srv.celebration.GetRoomBackgroundListReq;
import net.ihago.room.srv.celebration.GetRoomBackgroundListRes;
import net.ihago.room.srv.celebration.PreSetBackgroundInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ScreenService implements a {

    @NotNull
    private final j a;

    @Nullable
    private GetRoomBackgroundListRes b;

    @NotNull
    private final ScreenData c;

    public ScreenService() {
        this.a = k.b(ScreenService$rpcService$2.INSTANCE);
        this.c = new ScreenData();
    }

    public static final /* synthetic */ void b(ScreenService r0, String r1, GetRoomBackgroundListRes r2, b r3) {
        r0.i(r1, r2, r3);
    }

    public static final /* synthetic */ void c(ScreenService r0, GetRoomBackgroundListRes r1) {
        r0.b = r1;
    }

    private final PreSetBackgroundInfo d(int r3, List<PreSetBackgroundInfo> r4) {
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L14;
        Object r0 = r5.next();
        Integer r1 = ((PreSetBackgroundInfo) r0).bg_type;
        if (r1 != null) goto L9;
    L11:
        boolean r2 = false;
    L12:
        if (r2 == false) goto L4;
    L16:
        return (PreSetBackgroundInfo) r0;
    L9:
        if (r1.intValue() != r3) goto L11;
        r2 = true;
        goto L12
    L14:
        r0 = null;
        goto L16
    }

    private final net.ihago.room.srv.celebration.a f() {
        return (net.ihago.room.srv.celebration.a) this.a.getValue();
    }

    private final boolean h() {
        GetRoomBackgroundListRes r0 = this.b;
        if (r0 == null) goto L11;
        Intrinsics.e(r0);
        List<PreSetBackgroundInfo> r1 = r0.pre_set_bg_list;
        Intrinsics.checkNotNullExpressionValue(r1, "originalRes!!.pre_set_bg_list");
        Iterator<T> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L16;
        if (Intrinsics.c(((PreSetBackgroundInfo) r2.next()).pre_set_word, e().getText()) == false) goto L6;
        return true;
    L16:
        return false;
    L11:
        return false;
    }

    private final void i(String r9, GetRoomBackgroundListRes r10, b<GetRoomBackgroundListRes> r11) {
        e().setCurCid(r9);
        ScreenData r12 = e();
        Integer r0 = r10.current_bg_type;
        Intrinsics.checkNotNullExpressionValue(r0, "res.current_bg_type");
        r12.setBgType(r0.intValue());
        ScreenData r13 = e();
        String r1 = r10.basic_layout_url.basic_layout_url;
        Intrinsics.checkNotNullExpressionValue(r1, "res.basic_layout_url.basic_layout_url");
        r13.setBgRoom(r1);
        e().setTextColor(i.e(r10.text_color.current_word_color));
        e().setTextSerials(r.X0(r.e(r10.customized_word_content.serial)));
        ScreenData r14 = e();
        List<BGInfo> r2 = r10.customized_upload_bg_list.bg_infos;
        Intrinsics.checkNotNullExpressionValue(r2, "res.customized_upload_bg_list.bg_infos");
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r2.iterator();
    L3:
        String r5 = null;
        if (r4.hasNext() == false) goto L13;
        BGInfo r6 = (BGInfo) r4.next();
        Integer r7 = r6.audit_status;
        int r8 = AuditStatus.AuditStatusSuc.getValue();
        if (r7 != null) goto L9;
    L11:
        if (r5 == null) goto L3;
        r3.add(r5);
        goto L3
    L9:
        if (r7.intValue() != r8) goto L11;
        r5 = r6.serial;
        goto L11
    L13:
        r14.setBgSerials(r.X0(r3));
        ArrayList r15 = new ArrayList();
        List<BGInfo> r16 = r10.customized_upload_bg_list.bg_infos;
        Intrinsics.checkNotNullExpressionValue(r16, "res.customized_upload_bg_list.bg_infos");
        ArrayList r17 = new ArrayList();
        Iterator<T> r18 = r16.iterator();
    L15:
        if (r18.hasNext() == false) goto L25;
        BGInfo r19 = (BGInfo) r18.next();
        Integer r20 = r19.audit_status;
        int r21 = AuditStatus.AuditStatusSuc.getValue();
        if (r20 != null) goto L20;
    L22:
        String r22 = null;
    L23:
        if (r22 == null) goto L15;
        r17.add(r22);
        goto L15
    L20:
        if (r20.intValue() != r21) goto L22;
        r22 = r19.url;
        goto L23
    L25:
        r15.addAll(r17);
        if (r15.isEmpty() == false) goto L28;
        r15.add("https://o-static.ihago.net/cdyres/5fd66a34062800b6f6da66c0602d30dd/fes_custom_bg_default.webp");
    L28:
        e().setCustomBgUrls(r15);
        Integer r23 = r10.current_bg_type;
        int r24 = BGType.BgTypeParty.getValue();
        if (r23 != null) goto L32;
    L34:
        int r25 = BGType.BgTypeWedding.getValue();
        if (r23 != null) goto L38;
    L40:
        boolean r26 = false;
    L41:
        if (r26 == false) goto L43;
    L42:
        boolean r27 = true;
    L51:
        if (r27 == false) goto L67;
        Integer r28 = r10.current_bg_type;
        Intrinsics.checkNotNullExpressionValue(r28, "res.current_bg_type");
        int r29 = r28.intValue();
        List<PreSetBackgroundInfo> r30 = r10.pre_set_bg_list;
        Intrinsics.checkNotNullExpressionValue(r30, "res.pre_set_bg_list");
        PreSetBackgroundInfo r31 = d(r29, r30);
        if (r31 == null) goto L68;
        String r32 = r10.customized_word_content.current_content;
        Intrinsics.checkNotNullExpressionValue(r32, "res.customized_word_content.current_content");
        if (r32.length() != 0) goto L57;
        boolean r33 = true;
    L58:
        if (r33 == false) goto L65;
        String r34 = r10.customized_word_content.serial;
        Intrinsics.checkNotNullExpressionValue(r34, "res.customized_word_content.serial");
        if (r34.length() != 0) goto L62;
        boolean r35 = true;
    L63:
        if (r35 == false) goto L65;
        ScreenData r36 = e();
        String r37 = r31.pre_set_word;
        Intrinsics.checkNotNullExpressionValue(r37, "it.pre_set_word");
        r36.notifyText(r37);
    L66:
        ScreenData r38 = e();
        String r39 = r31.url;
        Intrinsics.checkNotNullExpressionValue(r39, "it.url");
        r38.setBgUrls(r.r(new String[]{r39}));
        goto L68
    L62:
        r35 = false;
    L65:
        ScreenData r40 = e();
        String r41 = r10.customized_word_content.current_content;
        Intrinsics.checkNotNullExpressionValue(r41, "res.customized_word_content.current_content");
        r40.notifyText(r41);
        goto L66
    L57:
        r33 = false;
    L68:
        if (r11 == null) goto L81;
        r11.O1(r10, new Object[0]);
        return;
    L81:
        return;
    L67:
        ScreenData r42 = e();
        String r43 = r10.customized_word_content.current_content;
        Intrinsics.checkNotNullExpressionValue(r43, "res.customized_word_content.current_content");
        r42.notifyText(r43);
        e().setBgUrls(e().getCustomBgUrls());
        goto L68
    L43:
        int r44 = BGType.BgTypeBirthDay.getValue();
        if (r23 != null) goto L47;
    L49:
        r27 = false;
        goto L51
    L47:
        if (r23.intValue() != r44) goto L49;
    L38:
        if (r23.intValue() != r25) goto L40;
    L33:
        r26 = true;
        goto L41
    L32:
        if (r23.intValue() != r24) goto L34;
        goto L33
    }

    @Override // com.yy.hiyo.festival.base.a
    public void AN(@NotNull final String r4, @Nullable final b<GetRoomBackgroundListRes> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        if (Intrinsics.c(r4, e().getCurCid()) == true) goto L5;
        e().reset();
        this.b = null;
    L5:
        net.ihago.room.srv.celebration.a r0 = f();
        GetRoomBackgroundListReq r1 = new GetRoomBackgroundListReq.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().build()");
        r0.c(r1).d(r4).a().a(new ScreenService$requestScreenSetting$1(this, r4, r5)).a(new ScreenService$requestScreenSetting$2(r5));
    }

    @Override // com.yy.hiyo.festival.base.a
    public void Dv(int r3) {
        GetRoomBackgroundListRes r0 = this.b;
        if (r0 == null) goto L8;
        List<PreSetBackgroundInfo> r1 = r0.pre_set_bg_list;
        Intrinsics.checkNotNullExpressionValue(r1, "res.pre_set_bg_list");
        PreSetBackgroundInfo r4 = d(r3, r1);
        if (r4 == null) goto L9;
        ScreenData r2 = e();
        String r5 = r4.pre_set_word;
        Intrinsics.checkNotNullExpressionValue(r5, "it.pre_set_word");
        r2.notifyText(r5);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.festival.base.a
    @NotNull
    public List<String> GE() {
        return e().getBgSerials();
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ e M() {
        return e();
    }

    @Override // com.yy.hiyo.festival.base.a
    public void VH(int r6) {
        if (r6 == e().getBgType()) goto L26;
        GetRoomBackgroundListRes r0 = this.b;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r6 != BGType.BgTypeParty.getValue()) goto L10;
    L8:
        boolean r1 = true;
    L13:
        if (r1 == false) goto L16;
    L14:
        boolean r2 = true;
    L19:
        if (r2 == false) goto L23;
        List<PreSetBackgroundInfo> r3 = r0.pre_set_bg_list;
        Intrinsics.checkNotNullExpressionValue(r3, "res.pre_set_bg_list");
        PreSetBackgroundInfo r4 = d(r6, r3);
        if (r4 == null) goto L28;
        ScreenData r5 = e();
        String r7 = r4.url;
        Intrinsics.checkNotNullExpressionValue(r7, "it.url");
        r5.setBgUrls(r.r(new String[]{r7}));
    L24:
        e().setBgType(r6);
        return;
    L28:
        return;
    L23:
        e().setBgUrls(e().getCustomBgUrls());
        goto L24
    L16:
        if (r6 == BGType.BgTypeBirthDay.getValue()) goto L14;
        r2 = false;
        goto L19
    L10:
        if (r6 == BGType.BgTypeWedding.getValue()) goto L8;
        r1 = false;
        goto L13
    }

    @Override // com.yy.hiyo.festival.base.a
    public void Xa(@NotNull com.yy.hiyo.festival.base.b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.k.a;
        r0.obj = r3;
        v.r().v(r0);
    }

    @NotNull
    public ScreenData e() {
        return this.c;
    }

    @Override // com.yy.hiyo.festival.base.a
    @NotNull
    public List<String> gN() {
        return e().getTextSerials();
    }

    @Override // com.yy.hiyo.festival.base.a
    public boolean p5() {
        if (CommonExtensionsKt.k(e().getText()) == true) goto L5;
    L7:
        return false;
    L5:
        if (h() == true) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.festival.base.a
    public boolean xI() {
        if (e().getBgType() != BGType.BGTypeCustomized.getValue()) goto L5;
        return true;
    L5:
        return false;
    }
}
