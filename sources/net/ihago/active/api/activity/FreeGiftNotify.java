package net.ihago.active.api.activity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class FreeGiftNotify extends AndroidMessage<FreeGiftNotify, Builder> {
    public static final ProtoAdapter<FreeGiftNotify> ADAPTER = null;
    public static final Parcelable.Creator<FreeGiftNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.active.api.activity.PropOne#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<PropOne> props;

    public static final class Builder extends Message.Builder<FreeGiftNotify, Builder> {
        public List<PropOne> props;

        public Builder() {
            this.props = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FreeGiftNotify build() {
            return new FreeGiftNotify(this.props, super.buildUnknownFields());
        }

        public Builder props(List<PropOne> r1) {
            Internal.checkElementsNotNull(r1);
            this.props = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FreeGiftNotify> r0 = ProtoAdapter.newMessageAdapter(FreeGiftNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public FreeGiftNotify(List<PropOne> r2) {
        this(r2, ByteString.EMPTY);
    }

    public FreeGiftNotify(List<PropOne> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.props = Internal.immutableCopyOf("props", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FreeGiftNotify) == true) goto L8;
        return false;
    L8:
        FreeGiftNotify r6 = (FreeGiftNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.props.equals(r6.props) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.props.hashCode();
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
        r0.props = Internal.copyOf(this.props);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
