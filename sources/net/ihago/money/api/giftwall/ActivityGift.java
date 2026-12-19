package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ActivityGift extends AndroidMessage<ActivityGift, Builder> {
    public static final ProtoAdapter<ActivityGift> ADAPTER = null;
    public static final Parcelable.Creator<ActivityGift> CREATOR = null;
    public static final String DEFAULT_ACTIVITY_NAME = "";
    public static final Long DEFAULT_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String activity_name;

    @WireField(adapter = "net.ihago.money.api.giftwall.Gift#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Gift> gifts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long timestamp;

    public static final class Builder extends Message.Builder<ActivityGift, Builder> {
        public String activity_name;
        public List<Gift> gifts;
        public long timestamp;

        public Builder() {
            this.gifts = Internal.newMutableList();
        }

        public Builder activity_name(String r1) {
            this.activity_name = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ActivityGift build() {
            return new ActivityGift(Long.valueOf(this.timestamp), this.gifts, this.activity_name, super.buildUnknownFields());
        }

        public Builder gifts(List<Gift> r1) {
            Internal.checkElementsNotNull(r1);
            this.gifts = r1;
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ActivityGift> r0 = ProtoAdapter.newMessageAdapter(ActivityGift.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TIMESTAMP = 0L;
    }

    public ActivityGift(Long r2, List<Gift> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ActivityGift(Long r2, List<Gift> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.timestamp = r2;
        this.gifts = Internal.immutableCopyOf("gifts", r3);
        this.activity_name = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActivityGift) == true) goto L8;
        return false;
    L8:
        ActivityGift r6 = (ActivityGift) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L17;
        if (this.gifts.equals(r6.gifts) == false) goto L17;
        if (Internal.equals(this.activity_name, r6.activity_name) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.timestamp;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.gifts.hashCode()) * 37;
        String r6 = this.activity_name;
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
        r0.timestamp = this.timestamp.longValue();
        r0.gifts = Internal.copyOf(this.gifts);
        r0.activity_name = this.activity_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
