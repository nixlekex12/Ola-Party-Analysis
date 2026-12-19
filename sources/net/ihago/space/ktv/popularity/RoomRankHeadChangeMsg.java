package net.ihago.space.ktv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomRankHeadChangeMsg extends AndroidMessage<RoomRankHeadChangeMsg, Builder> {
    public static final ProtoAdapter<RoomRankHeadChangeMsg> ADAPTER = null;
    public static final Parcelable.Creator<RoomRankHeadChangeMsg> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> user_images;

    public static final class Builder extends Message.Builder<RoomRankHeadChangeMsg, Builder> {
        public List<String> user_images;

        public Builder() {
            this.user_images = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomRankHeadChangeMsg build() {
            return new RoomRankHeadChangeMsg(this.user_images, super.buildUnknownFields());
        }

        public Builder user_images(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_images = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomRankHeadChangeMsg> r0 = ProtoAdapter.newMessageAdapter(RoomRankHeadChangeMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RoomRankHeadChangeMsg(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public RoomRankHeadChangeMsg(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.user_images = Internal.immutableCopyOf("user_images", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomRankHeadChangeMsg) == true) goto L8;
        return false;
    L8:
        RoomRankHeadChangeMsg r6 = (RoomRankHeadChangeMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.user_images.equals(r6.user_images) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.user_images.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.user_images = Internal.copyOf(this.user_images);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
