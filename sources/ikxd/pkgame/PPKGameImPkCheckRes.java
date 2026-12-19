package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PPKGameImPkCheckRes extends AndroidMessage<PPKGameImPkCheckRes, Builder> {
    public static final ProtoAdapter<PPKGameImPkCheckRes> ADAPTER = null;
    public static final Parcelable.Creator<PPKGameImPkCheckRes> CREATOR = null;
    public static final Boolean DEFAULT_B_VALID = null;
    public static final Long DEFAULT_REMAIN_SECOND = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean b_valid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long remain_second;

    public static final class Builder extends Message.Builder<PPKGameImPkCheckRes, Builder> {
        public boolean b_valid;
        public long remain_second;

        public Builder() {
        }

        public Builder b_valid(Boolean r1) {
            this.b_valid = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PPKGameImPkCheckRes build() {
            return new PPKGameImPkCheckRes(Boolean.valueOf(this.b_valid), Long.valueOf(this.remain_second), super.buildUnknownFields());
        }

        public Builder remain_second(Long r3) {
            this.remain_second = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PPKGameImPkCheckRes> r0 = ProtoAdapter.newMessageAdapter(PPKGameImPkCheckRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_B_VALID = Boolean.FALSE;
        DEFAULT_REMAIN_SECOND = 0L;
    }

    public PPKGameImPkCheckRes(Boolean r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PPKGameImPkCheckRes(Boolean r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.b_valid = r2;
        this.remain_second = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PPKGameImPkCheckRes) == true) goto L8;
        return false;
    L8:
        PPKGameImPkCheckRes r6 = (PPKGameImPkCheckRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.b_valid, r6.b_valid) == false) goto L15;
        if (Internal.equals(this.remain_second, r6.remain_second) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.b_valid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.remain_second;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.b_valid = this.b_valid.booleanValue();
        r0.remain_second = this.remain_second.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
