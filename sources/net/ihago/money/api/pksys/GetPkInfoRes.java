package net.ihago.money.api.pksys;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPkInfoRes extends AndroidMessage<GetPkInfoRes, Builder> {
    public static final ProtoAdapter<GetPkInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPkInfoRes> CREATOR = null;
    public static final Long DEFAULT_MY_ADD_POWER = null;
    public static final String DEFAULT_MY_ICON = "";
    public static final Long DEFAULT_OTHER_ADD_POWER = null;
    public static final String DEFAULT_OTHER_ICON = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long my_add_power;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String my_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long other_add_power;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String other_icon;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetPkInfoRes, Builder> {
        public long my_add_power;
        public String my_icon;
        public long other_add_power;
        public String other_icon;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPkInfoRes build() {
            return new GetPkInfoRes(this.result, this.my_icon, this.other_icon, Long.valueOf(this.my_add_power), Long.valueOf(this.other_add_power), super.buildUnknownFields());
        }

        public Builder my_add_power(Long r3) {
            this.my_add_power = r3.longValue();
            return this;
        }

        public Builder my_icon(String r1) {
            this.my_icon = r1;
            return this;
        }

        public Builder other_add_power(Long r3) {
            this.other_add_power = r3.longValue();
            return this;
        }

        public Builder other_icon(String r1) {
            this.other_icon = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPkInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetPkInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MY_ADD_POWER = 0L;
        DEFAULT_OTHER_ADD_POWER = 0L;
    }

    public GetPkInfoRes(Result r8, String r9, String r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetPkInfoRes(Result r2, String r3, String r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.my_icon = r3;
        this.other_icon = r4;
        this.my_add_power = r5;
        this.other_add_power = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPkInfoRes) == true) goto L8;
        return false;
    L8:
        GetPkInfoRes r6 = (GetPkInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.my_icon, r6.my_icon) == false) goto L21;
        if (Internal.equals(this.other_icon, r6.other_icon) == false) goto L21;
        if (Internal.equals(this.my_add_power, r6.my_add_power) == false) goto L21;
        if (Internal.equals(this.other_add_power, r6.other_add_power) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.my_icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.other_icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.my_add_power;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.other_add_power;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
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
        r0.my_icon = this.my_icon;
        r0.other_icon = this.other_icon;
        r0.my_add_power = this.my_add_power.longValue();
        r0.other_add_power = this.other_add_power.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
