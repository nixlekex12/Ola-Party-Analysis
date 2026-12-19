package net.ihago.money.api.couples;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCpListRes extends AndroidMessage<GetCpListRes, Builder> {
    public static final ProtoAdapter<GetCpListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCpListRes> CREATOR = null;
    public static final String DEFAULT_CP_MAIN_PAGE = "";
    public static final Boolean DEFAULT_IS_MAIN = null;
    public static final Boolean DEFAULT_IS_OVER_AGE = null;
    public static final String DEFAULT_RANK_KEY = "";
    public static final String DEFAULT_RANK_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.couples.CpStatusInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<CpStatusInfo> cp_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String cp_main_page;

    @WireField(adapter = "net.ihago.money.api.couples.PriceInfo#ADAPTER", tag = 20)
    public final PriceInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean is_main;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean is_over_age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 23)
    public final List<String> label_texts;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String rank_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String rank_name;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetCpListRes, Builder> {
        public List<CpStatusInfo> cp_list;
        public String cp_main_page;
        public PriceInfo info;
        public boolean is_main;
        public boolean is_over_age;
        public List<String> label_texts;
        public Page page;
        public String rank_key;
        public String rank_name;
        public Result result;

        public Builder() {
            this.cp_list = Internal.newMutableList();
            this.label_texts = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCpListRes build() {
            return new GetCpListRes(this.result, this.page, this.rank_name, this.rank_key, this.cp_list, Boolean.valueOf(this.is_main), this.info, Boolean.valueOf(this.is_over_age), this.cp_main_page, this.label_texts, super.buildUnknownFields());
        }

        public Builder cp_list(List<CpStatusInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.cp_list = r1;
            return this;
        }

        public Builder cp_main_page(String r1) {
            this.cp_main_page = r1;
            return this;
        }

        public Builder info(PriceInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder is_main(Boolean r1) {
            this.is_main = r1.booleanValue();
            return this;
        }

        public Builder is_over_age(Boolean r1) {
            this.is_over_age = r1.booleanValue();
            return this;
        }

        public Builder label_texts(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.label_texts = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder rank_key(String r1) {
            this.rank_key = r1;
            return this;
        }

        public Builder rank_name(String r1) {
            this.rank_name = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCpListRes> r0 = ProtoAdapter.newMessageAdapter(GetCpListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_MAIN = r1;
        DEFAULT_IS_OVER_AGE = r1;
    }

    public GetCpListRes(Result r13, Page r14, String r15, String r16, List<CpStatusInfo> r17, Boolean r18, PriceInfo r19, Boolean r20, String r21, List<String> r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public GetCpListRes(Result r2, Page r3, String r4, String r5, List<CpStatusInfo> r6, Boolean r7, PriceInfo r8, Boolean r9, String r10, List<String> r11, ByteString r12) {
        super(ADAPTER, r12);
        this.result = r2;
        this.page = r3;
        this.rank_name = r4;
        this.rank_key = r5;
        this.cp_list = Internal.immutableCopyOf("cp_list", r6);
        this.is_main = r7;
        this.info = r8;
        this.is_over_age = r9;
        this.cp_main_page = r10;
        this.label_texts = Internal.immutableCopyOf("label_texts", r11);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCpListRes) == true) goto L8;
        return false;
    L8:
        GetCpListRes r6 = (GetCpListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L31;
        if (Internal.equals(this.page, r6.page) == false) goto L31;
        if (Internal.equals(this.rank_name, r6.rank_name) == false) goto L31;
        if (Internal.equals(this.rank_key, r6.rank_key) == false) goto L31;
        if (this.cp_list.equals(r6.cp_list) == false) goto L31;
        if (Internal.equals(this.is_main, r6.is_main) == false) goto L31;
        if (Internal.equals(this.info, r6.info) == false) goto L31;
        if (Internal.equals(this.is_over_age, r6.is_over_age) == false) goto L31;
        if (Internal.equals(this.cp_main_page, r6.cp_main_page) == false) goto L31;
        if (this.label_texts.equals(r6.label_texts) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.rank_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.rank_key;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.cp_list.hashCode()) * 37;
        Boolean r15 = this.is_main;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        PriceInfo r18 = this.info;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.is_over_age;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.cp_main_page;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = ((r23 + r3) * 37) + this.label_texts.hashCode();
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.page = this.page;
        r0.rank_name = this.rank_name;
        r0.rank_key = this.rank_key;
        r0.cp_list = Internal.copyOf(this.cp_list);
        r0.is_main = this.is_main.booleanValue();
        r0.info = this.info;
        r0.is_over_age = this.is_over_age.booleanValue();
        r0.cp_main_page = this.cp_main_page;
        r0.label_texts = Internal.copyOf(this.label_texts);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
