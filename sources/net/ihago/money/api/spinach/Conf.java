package net.ihago.money.api.spinach;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Conf extends AndroidMessage<Conf, Builder> {
    public static final ProtoAdapter<Conf> ADAPTER = null;
    public static final Parcelable.Creator<Conf> CREATOR = null;
    public static final Integer DEFAULT_DIAMOND = null;
    public static final Integer DEFAULT_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer diamond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    public static final class Builder extends Message.Builder<Conf, Builder> {
        public int diamond;
        public int id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Conf build() {
            return new Conf(Integer.valueOf(this.id), Integer.valueOf(this.diamond), super.buildUnknownFields());
        }

        public Builder diamond(Integer r1) {
            this.diamond = r1.intValue();
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Conf> r0 = ProtoAdapter.newMessageAdapter(Conf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_DIAMOND = 0;
    }

    public Conf(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public Conf(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = r2;
        this.diamond = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Conf) == true) goto L8;
        return false;
    L8:
        Conf r6 = (Conf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L15;
        if (Internal.equals(this.diamond, r6.diamond) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.diamond;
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
        r0.id = this.id.intValue();
        r0.diamond = this.diamond.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
