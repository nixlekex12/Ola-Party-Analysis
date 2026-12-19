package ikxd.msg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class BanInfoRes extends AndroidMessage<BanInfoRes, Builder> {
    public static final ProtoAdapter<BanInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<BanInfoRes> CREATOR = null;
    public static final Integer DEFAULT_ISBAN = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 1)
    public final Integer IsBan;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<BanInfoRes, Builder> {
        public int IsBan;

        public Builder() {
        }

        public Builder IsBan(Integer r1) {
            this.IsBan = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BanInfoRes build() {
            return new BanInfoRes(Integer.valueOf(this.IsBan), super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<BanInfoRes> r0 = ProtoAdapter.newMessageAdapter(BanInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ISBAN = 0;
    }

    public BanInfoRes(Integer r2) {
        this(r2, ByteString.EMPTY);
    }

    public BanInfoRes(Integer r2, ByteString r3) {
        super(ADAPTER, r3);
        this.IsBan = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BanInfoRes) == true) goto L8;
        return false;
    L8:
        BanInfoRes r6 = (BanInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.IsBan, r6.IsBan) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.IsBan;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.IsBan = this.IsBan.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
