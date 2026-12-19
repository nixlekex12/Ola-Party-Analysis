package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UploadCustomizedBackgroundRes extends AndroidMessage<UploadCustomizedBackgroundRes, Builder> {
    public static final ProtoAdapter<UploadCustomizedBackgroundRes> ADAPTER = null;
    public static final Parcelable.Creator<UploadCustomizedBackgroundRes> CREATOR = null;
    public static final String DEFAULT_SERIAL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String serial;

    public static final class Builder extends Message.Builder<UploadCustomizedBackgroundRes, Builder> {
        public Result result;
        public String serial;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UploadCustomizedBackgroundRes build() {
            return new UploadCustomizedBackgroundRes(this.result, this.serial, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder serial(String r1) {
            this.serial = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UploadCustomizedBackgroundRes> r0 = ProtoAdapter.newMessageAdapter(UploadCustomizedBackgroundRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UploadCustomizedBackgroundRes(Result r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UploadCustomizedBackgroundRes(Result r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.serial = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UploadCustomizedBackgroundRes) == true) goto L8;
        return false;
    L8:
        UploadCustomizedBackgroundRes r6 = (UploadCustomizedBackgroundRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (Internal.equals(this.serial, r6.serial) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.serial;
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
        r0.result = this.result;
        r0.serial = this.serial;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
