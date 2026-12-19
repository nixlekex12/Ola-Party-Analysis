package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import biz.TimeRange;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MatchEntry extends AndroidMessage<MatchEntry, Builder> {
    public static final ProtoAdapter<MatchEntry> ADAPTER = null;
    public static final Parcelable.Creator<MatchEntry> CREATOR = null;
    public static final Boolean DEFAULT_SHOW = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.TimeRange#ADAPTER", tag = 2)
    public final TimeRange match_entry_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean show;

    public static final class Builder extends Message.Builder<MatchEntry, Builder> {
        public TimeRange match_entry_time;
        public boolean show;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MatchEntry build() {
            return new MatchEntry(Boolean.valueOf(this.show), this.match_entry_time, super.buildUnknownFields());
        }

        public Builder match_entry_time(TimeRange r1) {
            this.match_entry_time = r1;
            return this;
        }

        public Builder show(Boolean r1) {
            this.show = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MatchEntry> r0 = ProtoAdapter.newMessageAdapter(MatchEntry.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHOW = Boolean.FALSE;
    }

    public MatchEntry(Boolean r2, TimeRange r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MatchEntry(Boolean r2, TimeRange r3, ByteString r4) {
        super(ADAPTER, r4);
        this.show = r2;
        this.match_entry_time = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchEntry) == true) goto L8;
        return false;
    L8:
        MatchEntry r6 = (MatchEntry) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.show, r6.show) == false) goto L15;
        if (Internal.equals(this.match_entry_time, r6.match_entry_time) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.show;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        TimeRange r6 = this.match_entry_time;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.show = this.show.booleanValue();
        r0.match_entry_time = this.match_entry_time;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
