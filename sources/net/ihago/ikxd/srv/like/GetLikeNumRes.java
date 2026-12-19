package net.ihago.ikxd.srv.like;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetLikeNumRes extends AndroidMessage<GetLikeNumRes, Builder> {
    public static final ProtoAdapter<GetLikeNumRes> ADAPTER = null;
    public static final Parcelable.Creator<GetLikeNumRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ikxd.srv.like.LikeOne#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<LikeOne> list;

    public static final class Builder extends Message.Builder<GetLikeNumRes, Builder> {
        public List<LikeOne> list;

        public Builder() {
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetLikeNumRes build() {
            return new GetLikeNumRes(this.list, super.buildUnknownFields());
        }

        public Builder list(List<LikeOne> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetLikeNumRes> r0 = ProtoAdapter.newMessageAdapter(GetLikeNumRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetLikeNumRes(List<LikeOne> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetLikeNumRes(List<LikeOne> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.list = Internal.immutableCopyOf("list", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetLikeNumRes) == true) goto L8;
        return false;
    L8:
        GetLikeNumRes r6 = (GetLikeNumRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.list.equals(r6.list) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.list.hashCode();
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
        r0.list = Internal.copyOf(this.list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
