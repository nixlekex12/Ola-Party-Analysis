package net.ihago.money.api.couples;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DataCardRes extends AndroidMessage<DataCardRes, Builder> {
    public static final ProtoAdapter<DataCardRes> ADAPTER = null;
    public static final Parcelable.Creator<DataCardRes> CREATOR = null;
    public static final Boolean DEFAULT_HAS_CP = null;
    public static final Boolean DEFAULT_IS_SHOW = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final Long DEFAULT_PRICE_AMOUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.couples.CoupleInfo#ADAPTER", tag = 11)
    public final CoupleInfo cp_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean has_cp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean is_show;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> other_cp_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long price_amount;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<DataCardRes, Builder> {
        public CoupleInfo cp_info;
        public boolean has_cp;
        public boolean is_show;
        public String jump_url;
        public List<String> other_cp_avatar;
        public long price_amount;
        public Result result;

        public Builder() {
            this.other_cp_avatar = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DataCardRes build() {
            return new DataCardRes(this.result, Boolean.valueOf(this.is_show), this.cp_info, this.other_cp_avatar, this.jump_url, Long.valueOf(this.price_amount), Boolean.valueOf(this.has_cp), super.buildUnknownFields());
        }

        public Builder cp_info(CoupleInfo r1) {
            this.cp_info = r1;
            return this;
        }

        public Builder has_cp(Boolean r1) {
            this.has_cp = r1.booleanValue();
            return this;
        }

        public Builder is_show(Boolean r1) {
            this.is_show = r1.booleanValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder other_cp_avatar(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.other_cp_avatar = r1;
            return this;
        }

        public Builder price_amount(Long r3) {
            this.price_amount = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<DataCardRes> r0 = ProtoAdapter.newMessageAdapter(DataCardRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_SHOW = r1;
        DEFAULT_PRICE_AMOUNT = 0L;
        DEFAULT_HAS_CP = r1;
    }

    public DataCardRes(Result r10, Boolean r11, CoupleInfo r12, List<String> r13, String r14, Long r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public DataCardRes(Result r2, Boolean r3, CoupleInfo r4, List<String> r5, String r6, Long r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.is_show = r3;
        this.cp_info = r4;
        this.other_cp_avatar = Internal.immutableCopyOf("other_cp_avatar", r5);
        this.jump_url = r6;
        this.price_amount = r7;
        this.has_cp = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DataCardRes) == true) goto L8;
        return false;
    L8:
        DataCardRes r6 = (DataCardRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.is_show, r6.is_show) == false) goto L25;
        if (Internal.equals(this.cp_info, r6.cp_info) == false) goto L25;
        if (this.other_cp_avatar.equals(r6.other_cp_avatar) == false) goto L25;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L25;
        if (Internal.equals(this.price_amount, r6.price_amount) == false) goto L25;
        if (Internal.equals(this.has_cp, r6.has_cp) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_show;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        CoupleInfo r9 = this.cp_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.other_cp_avatar.hashCode()) * 37;
        String r12 = this.jump_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.price_amount;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.has_cp;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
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
        r0.is_show = this.is_show.booleanValue();
        r0.cp_info = this.cp_info;
        r0.other_cp_avatar = Internal.copyOf(this.other_cp_avatar);
        r0.jump_url = this.jump_url;
        r0.price_amount = this.price_amount.longValue();
        r0.has_cp = this.has_cp.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
