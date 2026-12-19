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
public final class GetRelationRes extends AndroidMessage<GetRelationRes, Builder> {
    public static final ProtoAdapter<GetRelationRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRelationRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.follow.Error#ADAPTER", tag = 1)
    public final Error err;

    @WireField(adapter = "net.ihago.room.srv.follow.Relation#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Relation> relations;

    public static final class Builder extends Message.Builder<GetRelationRes, Builder> {
        public Error err;
        public List<Relation> relations;

        public Builder() {
            this.relations = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRelationRes build() {
            return new GetRelationRes(this.err, this.relations, super.buildUnknownFields());
        }

        public Builder err(Error r1) {
            this.err = r1;
            return this;
        }

        public Builder relations(List<Relation> r1) {
            Internal.checkElementsNotNull(r1);
            this.relations = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRelationRes> r0 = ProtoAdapter.newMessageAdapter(GetRelationRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetRelationRes(Error r2, List<Relation> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetRelationRes(Error r2, List<Relation> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.err = r2;
        this.relations = Internal.immutableCopyOf("relations", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRelationRes) == true) goto L8;
        return false;
    L8:
        GetRelationRes r6 = (GetRelationRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.err, r6.err) == false) goto L15;
        if (this.relations.equals(r6.relations) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Error r2 = this.err;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.relations.hashCode();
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
        r0.err = this.err;
        r0.relations = Internal.copyOf(this.relations);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
