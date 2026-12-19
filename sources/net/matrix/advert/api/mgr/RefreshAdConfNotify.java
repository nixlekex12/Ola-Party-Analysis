package net.matrix.advert.api.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RefreshAdConfNotify extends AndroidMessage<RefreshAdConfNotify, Builder> {
    public static final ProtoAdapter<RefreshAdConfNotify> ADAPTER = null;
    public static final Parcelable.Creator<RefreshAdConfNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> location_ids;

    public static final class Builder extends Message.Builder<RefreshAdConfNotify, Builder> {
        public List<Long> location_ids;

        public Builder() {
            this.location_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RefreshAdConfNotify build() {
            return new RefreshAdConfNotify(this.location_ids, super.buildUnknownFields());
        }

        public Builder location_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.location_ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RefreshAdConfNotify> r0 = ProtoAdapter.newMessageAdapter(RefreshAdConfNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RefreshAdConfNotify(List<Long> r2) {
        this(r2, ByteString.EMPTY);
    }

    public RefreshAdConfNotify(List<Long> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.location_ids = Internal.immutableCopyOf("location_ids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RefreshAdConfNotify) == true) goto L8;
        return false;
    L8:
        RefreshAdConfNotify r6 = (RefreshAdConfNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.location_ids.equals(r6.location_ids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.location_ids.hashCode();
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
        r0.location_ids = Internal.copyOf(this.location_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
