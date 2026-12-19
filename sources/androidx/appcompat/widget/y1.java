package androidx.appcompat.widget;

import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Movie;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.io.InputStream;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
class y1 extends Resources {
    private final Resources a;

    public y1(Resources r4) {
        super(r4.getAssets(), r4.getDisplayMetrics(), r4.getConfiguration());
        this.a = r4;
    }

    final Drawable a(int r1) throws Resources.NotFoundException {
        return super.getDrawable(r1);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getAnimation(int r2) throws Resources.NotFoundException {
        return this.a.getAnimation(r2);
    }

    @Override // android.content.res.Resources
    public boolean getBoolean(int r2) throws Resources.NotFoundException {
        return this.a.getBoolean(r2);
    }

    @Override // android.content.res.Resources
    public int getColor(int r2) throws Resources.NotFoundException {
        return this.a.getColor(r2);
    }

    @Override // android.content.res.Resources
    public ColorStateList getColorStateList(int r2) throws Resources.NotFoundException {
        return this.a.getColorStateList(r2);
    }

    @Override // android.content.res.Resources
    public Configuration getConfiguration() {
        return this.a.getConfiguration();
    }

    @Override // android.content.res.Resources
    public float getDimension(int r2) throws Resources.NotFoundException {
        return this.a.getDimension(r2);
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelOffset(int r2) throws Resources.NotFoundException {
        return this.a.getDimensionPixelOffset(r2);
    }

    @Override // android.content.res.Resources
    public int getDimensionPixelSize(int r2) throws Resources.NotFoundException {
        return this.a.getDimensionPixelSize(r2);
    }

    @Override // android.content.res.Resources
    public DisplayMetrics getDisplayMetrics() {
        return this.a.getDisplayMetrics();
    }

    @Override // android.content.res.Resources
    @RequiresApi
    public Drawable getDrawable(int r2, Resources.Theme r3) throws Resources.NotFoundException {
        return androidx.core.content.res.g.e(this.a, r2, r3);
    }

    @Override // android.content.res.Resources
    @RequiresApi
    public Drawable getDrawableForDensity(int r3, int r4) throws Resources.NotFoundException {
        return androidx.core.content.res.g.f(this.a, r3, r4, null);
    }

    @Override // android.content.res.Resources
    @RequiresApi
    public Drawable getDrawableForDensity(int r2, int r3, Resources.Theme r4) {
        return androidx.core.content.res.g.f(this.a, r2, r3, r4);
    }

    @Override // android.content.res.Resources
    public float getFraction(int r2, int r3, int r4) {
        return this.a.getFraction(r2, r3, r4);
    }

    @Override // android.content.res.Resources
    public int getIdentifier(String r2, String r3, String r4) {
        return this.a.getIdentifier(r2, r3, r4);
    }

    @Override // android.content.res.Resources
    public int[] getIntArray(int r2) throws Resources.NotFoundException {
        return this.a.getIntArray(r2);
    }

    @Override // android.content.res.Resources
    public int getInteger(int r2) throws Resources.NotFoundException {
        return this.a.getInteger(r2);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getLayout(int r2) throws Resources.NotFoundException {
        return this.a.getLayout(r2);
    }

    @Override // android.content.res.Resources
    public Movie getMovie(int r2) throws Resources.NotFoundException {
        return this.a.getMovie(r2);
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int r2, int r3) throws Resources.NotFoundException {
        return this.a.getQuantityString(r2, r3);
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int r2, int r3, Object... r4) throws Resources.NotFoundException {
        return this.a.getQuantityString(r2, r3, r4);
    }

    @Override // android.content.res.Resources
    public CharSequence getQuantityText(int r2, int r3) throws Resources.NotFoundException {
        return this.a.getQuantityText(r2, r3);
    }

    @Override // android.content.res.Resources
    public String getResourceEntryName(int r2) throws Resources.NotFoundException {
        return this.a.getResourceEntryName(r2);
    }

    @Override // android.content.res.Resources
    public String getResourceName(int r2) throws Resources.NotFoundException {
        return this.a.getResourceName(r2);
    }

    @Override // android.content.res.Resources
    public String getResourcePackageName(int r2) throws Resources.NotFoundException {
        return this.a.getResourcePackageName(r2);
    }

    @Override // android.content.res.Resources
    public String getResourceTypeName(int r2) throws Resources.NotFoundException {
        return this.a.getResourceTypeName(r2);
    }

    @Override // android.content.res.Resources
    public String getString(int r2) throws Resources.NotFoundException {
        return this.a.getString(r2);
    }

    @Override // android.content.res.Resources
    public String getString(int r2, Object... r3) throws Resources.NotFoundException {
        return this.a.getString(r2, r3);
    }

    @Override // android.content.res.Resources
    public String[] getStringArray(int r2) throws Resources.NotFoundException {
        return this.a.getStringArray(r2);
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int r2) throws Resources.NotFoundException {
        return this.a.getText(r2);
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int r2, CharSequence r3) {
        return this.a.getText(r2, r3);
    }

    @Override // android.content.res.Resources
    public CharSequence[] getTextArray(int r2) throws Resources.NotFoundException {
        return this.a.getTextArray(r2);
    }

    @Override // android.content.res.Resources
    public void getValue(int r2, TypedValue r3, boolean r4) throws Resources.NotFoundException {
        this.a.getValue(r2, r3, r4);
    }

    @Override // android.content.res.Resources
    public void getValue(String r2, TypedValue r3, boolean r4) throws Resources.NotFoundException {
        this.a.getValue(r2, r3, r4);
    }

    @Override // android.content.res.Resources
    @RequiresApi
    public void getValueForDensity(int r2, int r3, TypedValue r4, boolean r5) throws Resources.NotFoundException {
        androidx.appcompat.resources.a.a(this.a, r2, r3, r4, r5);
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getXml(int r2) throws Resources.NotFoundException {
        return this.a.getXml(r2);
    }

    @Override // android.content.res.Resources
    public TypedArray obtainAttributes(AttributeSet r2, int[] r3) {
        return this.a.obtainAttributes(r2, r3);
    }

    @Override // android.content.res.Resources
    public TypedArray obtainTypedArray(int r2) throws Resources.NotFoundException {
        return this.a.obtainTypedArray(r2);
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int r2) throws Resources.NotFoundException {
        return this.a.openRawResource(r2);
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int r2, TypedValue r3) throws Resources.NotFoundException {
        return this.a.openRawResource(r2, r3);
    }

    @Override // android.content.res.Resources
    public AssetFileDescriptor openRawResourceFd(int r2) throws Resources.NotFoundException {
        return this.a.openRawResourceFd(r2);
    }

    @Override // android.content.res.Resources
    public void parseBundleExtra(String r2, AttributeSet r3, Bundle r4) throws XmlPullParserException {
        this.a.parseBundleExtra(r2, r3, r4);
    }

    @Override // android.content.res.Resources
    public void parseBundleExtras(XmlResourceParser r2, Bundle r3) throws XmlPullParserException, IOException {
        this.a.parseBundleExtras(r2, r3);
    }

    @Override // android.content.res.Resources
    public void updateConfiguration(Configuration r2, DisplayMetrics r3) {
        super.updateConfiguration(r2, r3);
        Resources r0 = this.a;
        if (r0 == null) goto L6;
        r0.updateConfiguration(r2, r3);
        return;
    }
}
