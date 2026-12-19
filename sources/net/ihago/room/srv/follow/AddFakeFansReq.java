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
public final class AddFakeFansReq extends AndroidMessage<AddFakeFansReq, Builder> {
    public static final ProtoAdapter<AddFakeFansReq> ADAPTER = null;
    public static final Parcelable.Creator<AddFakeFansReq> CREATOR = null;
    public static final Long DEFAULT_TARGET_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> fake_fans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long target_uid;

    public static final class Builder extends Message.Builder<AddFakeFansReq, Builder> {
        public List<Long> fake_fans;
        public long target_uid;

        public Builder() {
            this.fake_fans = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddFakeFansReq build() {
            return new AddFakeFansReq(Long.valueOf(this.target_uid), this.fake_fans, super.buildUnknownFields());
        }

        public Builder fake_fans(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.fake_fans = r1;
            return this;
        }

        public Builder target_uid(Long r3) {
            this.target_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AddFakeFansReq> r0 = ProtoAdapter.newMessageAdapter(AddFakeFansReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TARGET_UID = 0L;
    }

    public AddFakeFansReq(Long r2, List<Long> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public AddFakeFansReq(Long r2, List<Long> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.target_uid = r2;
        this.fake_fans = Internal.immutableCopyOf("fake_fans", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddFakeFansReq) == true) goto L8;
        return false;
    L8:
        AddFakeFansReq r6 = (AddFakeFansReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.target_uid, r6.target_uid) == false) goto L15;
        if (this.fake_fans.equals(r6.fake_fans) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.target_uid;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.fake_fans.hashCode();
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
        r0.target_uid = this.target_uid.longValue();
        r0.fake_fans = Internal.copyOf(this.fake_fans);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
