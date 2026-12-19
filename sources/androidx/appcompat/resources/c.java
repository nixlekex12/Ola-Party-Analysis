package androidx.appcompat.resources;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public class c {
    @NonNull
    @DoNotInline
    public static Drawable a(@NonNull Resources r0, @NonNull XmlPullParser r1, @NonNull AttributeSet r2, @Nullable Resources.Theme r3) throws IOException, XmlPullParserException {
        return Drawable.createFromXmlInner(r0, r1, r2, r3);
    }

    @DoNotInline
    public static int b(@NonNull TypedArray r0) {
        return r0.getChangingConfigurations();
    }

    @DoNotInline
    public static void c(@NonNull Drawable r0, @NonNull Resources r1, @NonNull XmlPullParser r2, @NonNull AttributeSet r3, @Nullable Resources.Theme r4) throws IOException, XmlPullParserException {
        r0.inflate(r1, r2, r3, r4);
    }
}
