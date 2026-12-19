package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGrayReq extends AndroidMessage<GetGrayReq, Builder> {
    public static final ProtoAdapter<GetGrayReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGrayReq> CREATOR = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> Names;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<GetGrayReq, Builder> {
        public List<String> Names;

        public Builder() {
            this.Names = Internal.newMutableList();
        }

        public Builder Names(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.Names = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGrayReq build() {
            return new GetGrayReq(this.Names, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<GetGrayReq> r0 = ProtoAdapter.newMessageAdapter(GetGrayReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGrayReq(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetGrayReq(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.Names = Internal.immutableCopyOf("Names", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGrayReq) == true) goto L8;
        return false;
    L8:
        GetGrayReq r6 = (GetGrayReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.Names.equals(r6.Names) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.Names.hashCode();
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
        r0.Names = Internal.copyOf(this.Names);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
