package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PPkGameSinglePlayerGameRes extends AndroidMessage<PPkGameSinglePlayerGameRes, Builder> {
    public static final ProtoAdapter<PPkGameSinglePlayerGameRes> ADAPTER = null;
    public static final Parcelable.Creator<PPkGameSinglePlayerGameRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.pkgame.PPkGameGameResource#ADAPTER", tag = 1)
    public final PPkGameGameResource resource;

    public static final class Builder extends Message.Builder<PPkGameSinglePlayerGameRes, Builder> {
        public PPkGameGameResource resource;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PPkGameSinglePlayerGameRes build() {
            return new PPkGameSinglePlayerGameRes(this.resource, super.buildUnknownFields());
        }

        public Builder resource(PPkGameGameResource r1) {
            this.resource = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PPkGameSinglePlayerGameRes> r0 = ProtoAdapter.newMessageAdapter(PPkGameSinglePlayerGameRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public PPkGameSinglePlayerGameRes(PPkGameGameResource r2) {
        this(r2, ByteString.EMPTY);
    }

    public PPkGameSinglePlayerGameRes(PPkGameGameResource r2, ByteString r3) {
        super(ADAPTER, r3);
        this.resource = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PPkGameSinglePlayerGameRes) == true) goto L8;
        return false;
    L8:
        PPkGameSinglePlayerGameRes r6 = (PPkGameSinglePlayerGameRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.resource, r6.resource) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        PPkGameGameResource r2 = this.resource;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.resource = this.resource;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
