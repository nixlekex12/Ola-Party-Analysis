package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AddBlackReq extends AndroidMessage<AddBlackReq, Builder> {
    public static final ProtoAdapter<AddBlackReq> ADAPTER = null;
    public static final Parcelable.Creator<AddBlackReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public final List<Long> black_uid;

    public static final class Builder extends Message.Builder<AddBlackReq, Builder> {
        public List<Long> black_uid;

        public Builder() {
            this.black_uid = Internal.newMutableList();
        }

        public Builder black_uid(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.black_uid = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddBlackReq build() {
            return new AddBlackReq(this.black_uid, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<AddBlackReq> r0 = ProtoAdapter.newMessageAdapter(AddBlackReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AddBlackReq(List<Long> r2) {
        this(r2, ByteString.EMPTY);
    }

    public AddBlackReq(List<Long> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.black_uid = Internal.immutableCopyOf("black_uid", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddBlackReq) == true) goto L8;
        return false;
    L8:
        AddBlackReq r6 = (AddBlackReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.black_uid.equals(r6.black_uid) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.black_uid.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.black_uid = Internal.copyOf(this.black_uid);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
