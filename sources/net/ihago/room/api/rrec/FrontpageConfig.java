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
public final class FrontpageConfig extends AndroidMessage<FrontpageConfig, Builder> {
    public static final ProtoAdapter<FrontpageConfig> ADAPTER = null;
    public static final Parcelable.Creator<FrontpageConfig> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.TabPoz#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<TabPoz> tab_in_room;

    public static final class Builder extends Message.Builder<FrontpageConfig, Builder> {
        public List<TabPoz> tab_in_room;

        public Builder() {
            this.tab_in_room = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FrontpageConfig build() {
            return new FrontpageConfig(this.tab_in_room, super.buildUnknownFields());
        }

        public Builder tab_in_room(List<TabPoz> r1) {
            Internal.checkElementsNotNull(r1);
            this.tab_in_room = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FrontpageConfig> r0 = ProtoAdapter.newMessageAdapter(FrontpageConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public FrontpageConfig(List<TabPoz> r2) {
        this(r2, ByteString.EMPTY);
    }

    public FrontpageConfig(List<TabPoz> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.tab_in_room = Internal.immutableCopyOf("tab_in_room", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FrontpageConfig) == true) goto L8;
        return false;
    L8:
        FrontpageConfig r6 = (FrontpageConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.tab_in_room.equals(r6.tab_in_room) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.tab_in_room.hashCode();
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
        r0.tab_in_room = Internal.copyOf(this.tab_in_room);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
