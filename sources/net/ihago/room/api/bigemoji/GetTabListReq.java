package net.ihago.room.api.bigemoji;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTabListReq extends AndroidMessage<GetTabListReq, Builder> {
    public static final ProtoAdapter<GetTabListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTabListReq> CREATOR = null;
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 10)
    public final List<Integer> cases;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String version;

    public static final class Builder extends Message.Builder<GetTabListReq, Builder> {
        public List<Integer> cases;
        public String version;

        public Builder() {
            this.cases = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTabListReq build() {
            return new GetTabListReq(this.version, this.cases, super.buildUnknownFields());
        }

        public Builder cases(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.cases = r1;
            return this;
        }

        public Builder version(String r1) {
            this.version = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTabListReq> r0 = ProtoAdapter.newMessageAdapter(GetTabListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetTabListReq(String r2, List<Integer> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetTabListReq(String r2, List<Integer> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.version = r2;
        this.cases = Internal.immutableCopyOf("cases", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTabListReq) == true) goto L8;
        return false;
    L8:
        GetTabListReq r6 = (GetTabListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.version, r6.version) == false) goto L15;
        if (this.cases.equals(r6.cases) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.version;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.cases.hashCode();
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
        r0.version = this.version;
        r0.cases = Internal.copyOf(this.cases);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
