package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeRoomCard2DLevelConf extends AndroidMessage<ThemeRoomCard2DLevelConf, Builder> {
    public static final ProtoAdapter<ThemeRoomCard2DLevelConf> ADAPTER = null;
    public static final Parcelable.Creator<ThemeRoomCard2DLevelConf> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ThemeRoomCard2DLevelItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ThemeRoomCard2DLevelItem> level_items;

    public static final class Builder extends Message.Builder<ThemeRoomCard2DLevelConf, Builder> {
        public List<ThemeRoomCard2DLevelItem> level_items;

        public Builder() {
            this.level_items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeRoomCard2DLevelConf build() {
            return new ThemeRoomCard2DLevelConf(this.level_items, super.buildUnknownFields());
        }

        public Builder level_items(List<ThemeRoomCard2DLevelItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.level_items = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeRoomCard2DLevelConf> r0 = ProtoAdapter.newMessageAdapter(ThemeRoomCard2DLevelConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ThemeRoomCard2DLevelConf(List<ThemeRoomCard2DLevelItem> r2) {
        this(r2, ByteString.EMPTY);
    }

    public ThemeRoomCard2DLevelConf(List<ThemeRoomCard2DLevelItem> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.level_items = Internal.immutableCopyOf("level_items", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeRoomCard2DLevelConf) == true) goto L8;
        return false;
    L8:
        ThemeRoomCard2DLevelConf r6 = (ThemeRoomCard2DLevelConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.level_items.equals(r6.level_items) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.level_items.hashCode();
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
        r0.level_items = Internal.copyOf(this.level_items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
