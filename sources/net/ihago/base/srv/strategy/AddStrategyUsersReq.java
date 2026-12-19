package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AddStrategyUsersReq extends AndroidMessage<AddStrategyUsersReq, Builder> {
    public static final ProtoAdapter<AddStrategyUsersReq> ADAPTER = null;
    public static final Parcelable.Creator<AddStrategyUsersReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> target;

    public static final class Builder extends Message.Builder<AddStrategyUsersReq, Builder> {
        public List<Long> source;
        public List<Long> target;

        public Builder() {
            this.source = Internal.newMutableList();
            this.target = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddStrategyUsersReq build() {
            return new AddStrategyUsersReq(this.source, this.target, super.buildUnknownFields());
        }

        public Builder source(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.source = r1;
            return this;
        }

        public Builder target(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.target = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AddStrategyUsersReq> r0 = ProtoAdapter.newMessageAdapter(AddStrategyUsersReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AddStrategyUsersReq(List<Long> r2, List<Long> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public AddStrategyUsersReq(List<Long> r2, List<Long> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.source = Internal.immutableCopyOf("source", r2);
        this.target = Internal.immutableCopyOf("target", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddStrategyUsersReq) == true) goto L8;
        return false;
    L8:
        AddStrategyUsersReq r6 = (AddStrategyUsersReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.source.equals(r6.source) == false) goto L15;
        if (this.target.equals(r6.target) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (((unknownFields().hashCode() * 37) + this.source.hashCode()) * 37) + this.target.hashCode();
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
        r0.source = Internal.copyOf(this.source);
        r0.target = Internal.copyOf(this.target);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
