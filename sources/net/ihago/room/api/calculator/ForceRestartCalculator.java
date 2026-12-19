package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ForceRestartCalculator extends AndroidMessage<ForceRestartCalculator, Builder> {
    public static final ProtoAdapter<ForceRestartCalculator> ADAPTER = null;
    public static final Parcelable.Creator<ForceRestartCalculator> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_OPEN_UID = null;
    public static final Integer DEFAULT_PLAY_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 4)
    public final List<Integer> game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long open_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer play_type;

    public static final class Builder extends Message.Builder<ForceRestartCalculator, Builder> {
        public String cid;
        public List<Integer> game_id;
        public long open_uid;
        public int play_type;

        public Builder() {
            this.game_id = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ForceRestartCalculator build() {
            return new ForceRestartCalculator(this.cid, Long.valueOf(this.open_uid), Integer.valueOf(this.play_type), this.game_id, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder game_id(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_id = r1;
            return this;
        }

        public Builder open_uid(Long r3) {
            this.open_uid = r3.longValue();
            return this;
        }

        public Builder play_type(Integer r1) {
            this.play_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ForceRestartCalculator> r0 = ProtoAdapter.newMessageAdapter(ForceRestartCalculator.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPEN_UID = 0L;
        DEFAULT_PLAY_TYPE = 0;
    }

    public ForceRestartCalculator(String r7, Long r8, Integer r9, List<Integer> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ForceRestartCalculator(String r2, Long r3, Integer r4, List<Integer> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cid = r2;
        this.open_uid = r3;
        this.play_type = r4;
        this.game_id = Internal.immutableCopyOf("game_id", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ForceRestartCalculator) == true) goto L8;
        return false;
    L8:
        ForceRestartCalculator r6 = (ForceRestartCalculator) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (Internal.equals(this.open_uid, r6.open_uid) == false) goto L19;
        if (Internal.equals(this.play_type, r6.play_type) == false) goto L19;
        if (this.game_id.equals(r6.game_id) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.open_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.play_type;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.game_id.hashCode();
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
        r0.cid = this.cid;
        r0.open_uid = this.open_uid.longValue();
        r0.play_type = this.play_type.intValue();
        r0.game_id = Internal.copyOf(this.game_id);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
