package com.opensource.svgaplayer.proto;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class MovieEntity extends AndroidMessage<MovieEntity, Builder> {
    public static final ProtoAdapter<MovieEntity> ADAPTER = null;
    public static final Parcelable.Creator<MovieEntity> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.opensource.svgaplayer.proto.AudioEntity#ADAPTER", label = WireField.Label.REPEATED, returnDefaultValue = false, tag = 5)
    public final List<AudioEntity> audios;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", returnDefaultValue = false, tag = 3)
    public final Map<String, ByteString> images;

    @WireField(adapter = "com.opensource.svgaplayer.proto.MovieParams#ADAPTER", returnDefaultValue = false, tag = 2)
    public final MovieParams params;

    @WireField(adapter = "com.opensource.svgaplayer.proto.SpriteEntity#ADAPTER", label = WireField.Label.REPEATED, returnDefaultValue = false, tag = 4)
    public final List<SpriteEntity> sprites;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", returnDefaultValue = false, tag = 1)
    public final String version;

    public static final class Builder extends Message.Builder<MovieEntity, Builder> {
        public List<AudioEntity> audios;
        public Map<String, ByteString> images;
        public MovieParams params;
        public List<SpriteEntity> sprites;
        public String version;

        public Builder() {
            this.images = Internal.newMutableMap();
            this.sprites = Internal.newMutableList();
            this.audios = Internal.newMutableList();
        }

        public Builder audios(List<AudioEntity> r1) {
            Internal.checkElementsNotNull(r1);
            this.audios = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public MovieEntity build() {
            return new MovieEntity(this.version, this.params, this.images, this.sprites, this.audios, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder images(Map<String, ByteString> r1) {
            Internal.checkElementsNotNull(r1);
            this.images = r1;
            return this;
        }

        public Builder params(MovieParams r1) {
            this.params = r1;
            return this;
        }

        public Builder sprites(List<SpriteEntity> r1) {
            Internal.checkElementsNotNull(r1);
            this.sprites = r1;
            return this;
        }

        public Builder version(String r1) {
            this.version = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MovieEntity> r0 = ProtoAdapter.newMessageAdapter(MovieEntity.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public MovieEntity(String r8, MovieParams r9, Map<String, ByteString> r10, List<SpriteEntity> r11, List<AudioEntity> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public MovieEntity(String r2, MovieParams r3, Map<String, ByteString> r4, List<SpriteEntity> r5, List<AudioEntity> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.version = r2;
        this.params = r3;
        this.images = Internal.immutableCopyOf("images", r4);
        this.sprites = Internal.immutableCopyOf("sprites", r5);
        this.audios = Internal.immutableCopyOf("audios", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MovieEntity) == true) goto L8;
        return false;
    L8:
        MovieEntity r6 = (MovieEntity) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.version, r6.version) == false) goto L21;
        if (Internal.equals(this.params, r6.params) == false) goto L21;
        if (this.images.equals(r6.images) == false) goto L21;
        if (this.sprites.equals(r6.sprites) == false) goto L21;
        if (this.audios.equals(r6.audios) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.version;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        MovieParams r6 = this.params;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((((r5 + r3) * 37) + this.images.hashCode()) * 37) + this.sprites.hashCode()) * 37) + this.audios.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.version = this.version;
        r0.params = this.params;
        r0.images = Internal.copyOf(this.images);
        r0.sprites = Internal.copyOf(this.sprites);
        r0.audios = Internal.copyOf(this.audios);
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
