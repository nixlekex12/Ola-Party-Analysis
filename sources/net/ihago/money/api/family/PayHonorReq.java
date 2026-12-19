package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PayHonorReq extends AndroidMessage<PayHonorReq, Builder> {
    public static final ProtoAdapter<PayHonorReq> ADAPTER = null;
    public static final Parcelable.Creator<PayHonorReq> CREATOR = null;
    public static final Long DEFAULT_FAMILY_LV = null;
    public static final Long DEFAULT_FAMILY_SUB_LV = null;
    public static final Long DEFAULT_HONOR = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long family_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long family_sub_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long honor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 13)
    public final List<Integer> member_roles;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<PayHonorReq, Builder> {
        public long family_lv;
        public long family_sub_lv;
        public long honor;
        public List<Integer> member_roles;
        public long uid;

        public Builder() {
            this.member_roles = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PayHonorReq build() {
            return new PayHonorReq(Long.valueOf(this.uid), Long.valueOf(this.honor), Long.valueOf(this.family_lv), Long.valueOf(this.family_sub_lv), this.member_roles, super.buildUnknownFields());
        }

        public Builder family_lv(Long r3) {
            this.family_lv = r3.longValue();
            return this;
        }

        public Builder family_sub_lv(Long r3) {
            this.family_sub_lv = r3.longValue();
            return this;
        }

        public Builder honor(Long r3) {
            this.honor = r3.longValue();
            return this;
        }

        public Builder member_roles(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.member_roles = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PayHonorReq> r0 = ProtoAdapter.newMessageAdapter(PayHonorReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_HONOR = 0L;
        DEFAULT_FAMILY_LV = 0L;
        DEFAULT_FAMILY_SUB_LV = 0L;
    }

    public PayHonorReq(Long r8, Long r9, Long r10, Long r11, List<Integer> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public PayHonorReq(Long r2, Long r3, Long r4, Long r5, List<Integer> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.honor = r3;
        this.family_lv = r4;
        this.family_sub_lv = r5;
        this.member_roles = Internal.immutableCopyOf("member_roles", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PayHonorReq) == true) goto L8;
        return false;
    L8:
        PayHonorReq r6 = (PayHonorReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.honor, r6.honor) == false) goto L21;
        if (Internal.equals(this.family_lv, r6.family_lv) == false) goto L21;
        if (Internal.equals(this.family_sub_lv, r6.family_sub_lv) == false) goto L21;
        if (this.member_roles.equals(r6.member_roles) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.honor;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.family_lv;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.family_sub_lv;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.member_roles.hashCode();
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.honor = this.honor.longValue();
        r0.family_lv = this.family_lv.longValue();
        r0.family_sub_lv = this.family_sub_lv.longValue();
        r0.member_roles = Internal.copyOf(this.member_roles);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
