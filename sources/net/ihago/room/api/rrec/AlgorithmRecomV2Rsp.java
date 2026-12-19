package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AlgorithmRecomV2Rsp extends AndroidMessage<AlgorithmRecomV2Rsp, Builder> {
    public static final ProtoAdapter<AlgorithmRecomV2Rsp> ADAPTER = null;
    public static final Parcelable.Creator<AlgorithmRecomV2Rsp> CREATOR = null;
    public static final String DEFAULT_CONTEXT = "";
    public static final Boolean DEFAULT_IS_OK = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_ok;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<RoomTabItem> rooms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String token;

    public static final class Builder extends Message.Builder<AlgorithmRecomV2Rsp, Builder> {
        public String context;
        public boolean is_ok;
        public List<RoomTabItem> rooms;
        public String token;

        public Builder() {
            this.rooms = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AlgorithmRecomV2Rsp build() {
            return new AlgorithmRecomV2Rsp(Boolean.valueOf(this.is_ok), this.context, this.token, this.rooms, super.buildUnknownFields());
        }

        public Builder context(String r1) {
            this.context = r1;
            return this;
        }

        public Builder is_ok(Boolean r1) {
            this.is_ok = r1.booleanValue();
            return this;
        }

        public Builder rooms(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.rooms = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AlgorithmRecomV2Rsp> r0 = ProtoAdapter.newMessageAdapter(AlgorithmRecomV2Rsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_OK = Boolean.FALSE;
    }

    public AlgorithmRecomV2Rsp(Boolean r7, String r8, String r9, List<RoomTabItem> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public AlgorithmRecomV2Rsp(Boolean r2, String r3, String r4, List<RoomTabItem> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.is_ok = r2;
        this.context = r3;
        this.token = r4;
        this.rooms = Internal.immutableCopyOf("rooms", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AlgorithmRecomV2Rsp) == true) goto L8;
        return false;
    L8:
        AlgorithmRecomV2Rsp r6 = (AlgorithmRecomV2Rsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.is_ok, r6.is_ok) == false) goto L19;
        if (Internal.equals(this.context, r6.context) == false) goto L19;
        if (Internal.equals(this.token, r6.token) == false) goto L19;
        if (this.rooms.equals(r6.rooms) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_ok;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.context;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.token;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.rooms.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.is_ok = this.is_ok.booleanValue();
        r0.context = this.context;
        r0.token = this.token;
        r0.rooms = Internal.copyOf(this.rooms);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
