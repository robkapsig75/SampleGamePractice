package crc64500b7cc9868e8645;


public class SkiaViewAccelerated_MyOrientationListener
	extends android.view.OrientationEventListener
	implements
		mono.android.IGCUserPeer
{
/** @hide */
	public static final String __md_methods;
	static {
		__md_methods = 
			"n_onOrientationChanged:(I)V:GetOnOrientationChanged_IHandler\n" +
			"";
		mono.android.Runtime.register ("DrawnUi.Maui.Views.SkiaViewAccelerated+MyOrientationListener, DrawnUi.Maui", SkiaViewAccelerated_MyOrientationListener.class, __md_methods);
	}


	public SkiaViewAccelerated_MyOrientationListener (android.content.Context p0, int p1)
	{
		super (p0, p1);
		if (getClass () == SkiaViewAccelerated_MyOrientationListener.class) {
			mono.android.TypeManager.Activate ("DrawnUi.Maui.Views.SkiaViewAccelerated+MyOrientationListener, DrawnUi.Maui", "Android.Content.Context, Mono.Android:Android.Hardware.SensorDelay, Mono.Android", this, new java.lang.Object[] { p0, p1 });
		}
	}


	public SkiaViewAccelerated_MyOrientationListener (android.content.Context p0)
	{
		super (p0);
		if (getClass () == SkiaViewAccelerated_MyOrientationListener.class) {
			mono.android.TypeManager.Activate ("DrawnUi.Maui.Views.SkiaViewAccelerated+MyOrientationListener, DrawnUi.Maui", "Android.Content.Context, Mono.Android", this, new java.lang.Object[] { p0 });
		}
	}


	public void onOrientationChanged (int p0)
	{
		n_onOrientationChanged (p0);
	}

	private native void n_onOrientationChanged (int p0);

	private java.util.ArrayList refList;
	public void monodroidAddReference (java.lang.Object obj)
	{
		if (refList == null)
			refList = new java.util.ArrayList ();
		refList.add (obj);
	}

	public void monodroidClearReferences ()
	{
		if (refList != null)
			refList.clear ();
	}
}
