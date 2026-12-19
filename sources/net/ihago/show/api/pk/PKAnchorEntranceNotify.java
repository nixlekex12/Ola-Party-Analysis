package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PKAnchorEntranceNotify extends AndroidMessage<PKAnchorEntranceNotify, Builder> {
    public static final ProtoAdapter<PKAnchorEntranceNotify> ADAPTER = null;
    public static final Parcelable.Creator<PKAnchorEntranceNotify> CREATOR = null;
    public static final Boolean DEFAULT_IS_OPEN = null;
    public static final Long DEFAULT_ROUND_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.show.api.pk.AnchorEntrance#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<AnchorEntrance> entrances;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long round_time;

    public static final class Builder extends Message.Builder<PKAnchorEntranceNotify, Builder> {
        public List<AnchorEntrance> entrances;
        public boolean is_open;
        public long round_time;

        public Builder() {
            this.entrances = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PKAnchorEntranceNotify build() {
            return new PKAnchorEntranceNotify(Boolean.valueOf(this.is_open), Long.valueOf(this.round_time), this.entrances, super.buildUnknownFields());
        }

        public Builder entrances(List<AnchorEntrance> r1) {
            Internal.checkElementsNotNull(r1);
            this.entrances = r1;
            return this;
        }

        public Builder is_open(Boolean r1) {
            this.is_open = r1.booleanValue();
            return this;
        }

        public Builder round_time(Long r3) {
            this.round_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PKAnchorEntranceNotify> r0 = ProtoAdapter.newMessageAdapter(PKAnchorEntranceNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_OPEN = Boolean.FALSE;
        DEFAULT_ROUND_TIME = 0L;
    }

    public PKAnchorEntranceNotify(Boolean r2, Long r3, List<AnchorEntrance> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PKAnchorEntranceNotify(Boolean r2, Long r3, List<AnchorEntrance> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.is_open = r2;
        this.round_time = r3;
        this.entrances = Internal.immutableCopyOf("entrances", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PKAnchorEntranceNotify) == true) goto L8;
        return false;
    L8:
        PKAnchorEntranceNotify r6 = (PKAnchorEntranceNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.is_open, r6.is_open) == false) goto L17;
        if (Internal.equals(this.round_time, r6.round_time) == false) goto L17;
        if (this.entrances.equals(r6.entrances) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_open;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.round_time;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.entrances.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.is_open = this.is_open.booleanValue();
        r0.round_time = this.round_time.longValue();
        r0.entrances = Internal.copyOf(this.entrances);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
