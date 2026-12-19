package net.ihago.channel.srv.paidshow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class StepsConf extends AndroidMessage<StepsConf, Builder> {
    public static final ProtoAdapter<StepsConf> ADAPTER = null;
    public static final Parcelable.Creator<StepsConf> CREATOR = null;
    public static final Long DEFAULT_VIEWER_FREE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> tickets;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long viewer_free_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> viewers;

    public static final class Builder extends Message.Builder<StepsConf, Builder> {
        public List<Long> tickets;
        public long viewer_free_time;
        public List<Long> viewers;

        public Builder() {
            this.tickets = Internal.newMutableList();
            this.viewers = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StepsConf build() {
            return new StepsConf(this.tickets, this.viewers, Long.valueOf(this.viewer_free_time), super.buildUnknownFields());
        }

        public Builder tickets(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.tickets = r1;
            return this;
        }

        public Builder viewer_free_time(Long r3) {
            this.viewer_free_time = r3.longValue();
            return this;
        }

        public Builder viewers(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.viewers = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<StepsConf> r0 = ProtoAdapter.newMessageAdapter(StepsConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VIEWER_FREE_TIME = 0L;
    }

    public StepsConf(List<Long> r2, List<Long> r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public StepsConf(List<Long> r2, List<Long> r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.tickets = Internal.immutableCopyOf("tickets", r2);
        this.viewers = Internal.immutableCopyOf("viewers", r3);
        this.viewer_free_time = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StepsConf) == true) goto L8;
        return false;
    L8:
        StepsConf r6 = (StepsConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.tickets.equals(r6.tickets) == false) goto L17;
        if (this.viewers.equals(r6.viewers) == false) goto L17;
        if (Internal.equals(this.viewer_free_time, r6.viewer_free_time) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((((unknownFields().hashCode() * 37) + this.tickets.hashCode()) * 37) + this.viewers.hashCode()) * 37;
        Long r2 = this.viewer_free_time;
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
        r0.tickets = Internal.copyOf(this.tickets);
        r0.viewers = Internal.copyOf(this.viewers);
        r0.viewer_free_time = this.viewer_free_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
