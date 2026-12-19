package net.ihago.money.api.redpacket;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEntranceConfigRes extends AndroidMessage<GetEntranceConfigRes, Builder> {
    public static final ProtoAdapter<GetEntranceConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetEntranceConfigRes> CREATOR = null;
    public static final Boolean DEFAULT_HAS = null;
    public static final String DEFAULT_ICON_URL = "";
    public static final EntrancePosMode DEFAULT_MODE = null;
    public static final Integer DEFAULT_POS = null;
    public static final String DEFAULT_REASON = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _mode_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean has;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String icon_url;

    @WireField(adapter = "net.ihago.money.api.redpacket.EntrancePosMode#ADAPTER", tag = 4)
    public final EntrancePosMode mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer pos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String reason;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetEntranceConfigRes, Builder> {
        private int _mode_value;
        public boolean has;
        public String icon_url;
        public EntrancePosMode mode;
        public int pos;
        public String reason;
        public Result result;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._mode_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntranceConfigRes build() {
            return new GetEntranceConfigRes(this.result, Boolean.valueOf(this.has), this.reason, this.mode, this._mode_value, Integer.valueOf(this.pos), this.icon_url, super.buildUnknownFields());
        }

        public Builder has(Boolean r1) {
            this.has = r1.booleanValue();
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder mode(EntrancePosMode r2) {
            this.mode = r2;
            if (r2 == EntrancePosMode.UNRECOGNIZED) goto L5;
            this._mode_value = r2.getValue();
        L5:
            return this;
        }

        public Builder pos(Integer r1) {
            this.pos = r1.intValue();
            return this;
        }

        public Builder reason(String r1) {
            this.reason = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetEntranceConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetEntranceConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS = Boolean.FALSE;
        DEFAULT_MODE = EntrancePosMode.Last;
        DEFAULT_POS = 0;
    }

    public GetEntranceConfigRes(Result r10, Boolean r11, String r12, EntrancePosMode r13, int r14, Integer r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetEntranceConfigRes(Result r2, Boolean r3, String r4, EntrancePosMode r5, int r6, Integer r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_MODE.getValue();
        this.result = r2;
        this.has = r3;
        this.reason = r4;
        this.mode = r5;
        this._mode_value = r6;
        this.pos = r7;
        this.icon_url = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntranceConfigRes) == true) goto L8;
        return false;
    L8:
        GetEntranceConfigRes r6 = (GetEntranceConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.has, r6.has) == false) goto L25;
        if (Internal.equals(this.reason, r6.reason) == false) goto L25;
        if (Internal.equals(this.mode, r6.mode) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._mode_value), Integer.valueOf(r6._mode_value)) == false) goto L25;
        if (Internal.equals(this.pos, r6.pos) == false) goto L25;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L25;
        return true;
    }

    public final int getModeValue() {
        return this._mode_value;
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
        Boolean r6 = this.has;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.reason;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        EntrancePosMode r12 = this.mode;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._mode_value) * 37;
        Integer r15 = this.pos;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.icon_url;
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
        r0.has = this.has.booleanValue();
        r0.reason = this.reason;
        r0.mode = this.mode;
        Builder.access$002(r0, this._mode_value);
        r0.pos = this.pos.intValue();
        r0.icon_url = this.icon_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
