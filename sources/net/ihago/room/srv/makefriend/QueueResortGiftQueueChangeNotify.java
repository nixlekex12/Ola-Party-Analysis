package net.ihago.room.srv.makefriend;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class QueueResortGiftQueueChangeNotify extends AndroidMessage<QueueResortGiftQueueChangeNotify, Builder> {
    public static final ProtoAdapter<QueueResortGiftQueueChangeNotify> ADAPTER = null;
    public static final Parcelable.Creator<QueueResortGiftQueueChangeNotify> CREATOR = null;
    public static final Long DEFAULT_CURRENT_TOP_GIFT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long current_top_gift;

    @WireField(adapter = "net.ihago.room.srv.makefriend.ResortGiftQueueItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ResortGiftQueueItem> items;

    public static final class Builder extends Message.Builder<QueueResortGiftQueueChangeNotify, Builder> {
        public long current_top_gift;
        public List<ResortGiftQueueItem> items;

        public Builder() {
            this.items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QueueResortGiftQueueChangeNotify build() {
            return new QueueResortGiftQueueChangeNotify(this.items, Long.valueOf(this.current_top_gift), super.buildUnknownFields());
        }

        public Builder current_top_gift(Long r3) {
            this.current_top_gift = r3.longValue();
            return this;
        }

        public Builder items(List<ResortGiftQueueItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<QueueResortGiftQueueChangeNotify> r0 = ProtoAdapter.newMessageAdapter(QueueResortGiftQueueChangeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CURRENT_TOP_GIFT = 0L;
    }

    public QueueResortGiftQueueChangeNotify(List<ResortGiftQueueItem> r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public QueueResortGiftQueueChangeNotify(List<ResortGiftQueueItem> r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.items = Internal.immutableCopyOf("items", r2);
        this.current_top_gift = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QueueResortGiftQueueChangeNotify) == true) goto L8;
        return false;
    L8:
        QueueResortGiftQueueChangeNotify r6 = (QueueResortGiftQueueChangeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.items.equals(r6.items) == false) goto L15;
        if (Internal.equals(this.current_top_gift, r6.current_top_gift) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.items.hashCode()) * 37;
        Long r2 = this.current_top_gift;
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
        r0.items = Internal.copyOf(this.items);
        r0.current_top_gift = this.current_top_gift.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
