package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBgmInfringedPostInfoReq extends AndroidMessage<GetBgmInfringedPostInfoReq, Builder> {
    public static final ProtoAdapter<GetBgmInfringedPostInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetBgmInfringedPostInfoReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> post_ids;

    public static final class Builder extends Message.Builder<GetBgmInfringedPostInfoReq, Builder> {
        public List<String> post_ids;

        public Builder() {
            this.post_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBgmInfringedPostInfoReq build() {
            return new GetBgmInfringedPostInfoReq(this.post_ids, super.buildUnknownFields());
        }

        public Builder post_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.post_ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetBgmInfringedPostInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetBgmInfringedPostInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetBgmInfringedPostInfoReq(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetBgmInfringedPostInfoReq(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.post_ids = Internal.immutableCopyOf("post_ids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBgmInfringedPostInfoReq) == true) goto L8;
        return false;
    L8:
        GetBgmInfringedPostInfoReq r6 = (GetBgmInfringedPostInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.post_ids.equals(r6.post_ids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.post_ids.hashCode();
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
        r0.post_ids = Internal.copyOf(this.post_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
