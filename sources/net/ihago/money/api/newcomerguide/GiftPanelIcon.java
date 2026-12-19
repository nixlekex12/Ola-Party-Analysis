package net.ihago.money.api.newcomerguide;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftPanelIcon extends AndroidMessage<GiftPanelIcon, Builder> {
    public static final ProtoAdapter<GiftPanelIcon> ADAPTER = null;
    public static final Parcelable.Creator<GiftPanelIcon> CREATOR = null;
    public static final String DEFAULT_ICON = "";
    public static final Integer DEFAULT_INTERVAL = null;
    public static final Integer DEFAULT_KEEP_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer interval;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer keep_time;

    public static final class Builder extends Message.Builder<GiftPanelIcon, Builder> {
        public String icon;
        public int interval;
        public int keep_time;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftPanelIcon build() {
            return new GiftPanelIcon(this.icon, Integer.valueOf(this.keep_time), Integer.valueOf(this.interval), super.buildUnknownFields());
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder interval(Integer r1) {
            this.interval = r1.intValue();
            return this;
        }

        public Builder keep_time(Integer r1) {
            this.keep_time = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GiftPanelIcon> r0 = ProtoAdapter.newMessageAdapter(GiftPanelIcon.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_KEEP_TIME = 0;
        DEFAULT_INTERVAL = 0;
    }

    public GiftPanelIcon(String r2, Integer r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GiftPanelIcon(String r2, Integer r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.icon = r2;
        this.keep_time = r3;
        this.interval = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftPanelIcon) == true) goto L8;
        return false;
    L8:
        GiftPanelIcon r6 = (GiftPanelIcon) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.icon, r6.icon) == false) goto L17;
        if (Internal.equals(this.keep_time, r6.keep_time) == false) goto L17;
        if (Internal.equals(this.interval, r6.interval) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.icon;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.keep_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.interval;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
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
        r0.icon = this.icon;
        r0.keep_time = this.keep_time.intValue();
        r0.interval = this.interval.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
