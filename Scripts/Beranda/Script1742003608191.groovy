import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.closeBrowser()

WebUI.openBrowser('')

//TC-001 Verifikasi Halaman Beranda apakah urlnya sudah sesuai
WebUI.navigateToUrl('https://www.apotek-k24.com/home')
urlHome = WebUI.getUrl()
if(urlHome=='https://www.apotek-k24.com/home') {
	System.out.println("TC-001 Verifikasi Halaman Beranda apakah urlnya sudah sesuai - Passed")
} else {
	System.out.("TC-001 Verifikasi Halaman Beranda apakah urlnya sudah sesuai - Failed")
}

//TC-016 Verifikasi apakah popup penawaran franchise muncul
WebUI.waitForElementVisible(findTestObject('Page_Apotek K-24/div_PELUANG BISNIS_myModal'), 0)
println('TC-016 Verifikasi apakah popup penawaran franchise muncul - Passed')
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))

//TC-004 Verifikasi tautan Verifikasi tautan menu Beranda
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Beranda'))
WebUI.waitForElementVisible(findTestObject('Page_Apotek K-24/div_PELUANG BISNIS_myModal'), 0)
println('TC-004 Verifikasi tautan Verifikasi tautan menu Beranda - Passed')

//TC-002 Verifikasi elemen Page Header
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
WebUI.waitForElementVisible(findTestObject('Page_Apotek K-24/PageHeader'), 0)
println("TC-002 Verifikasi elemen Page Header - Passed")

//TC-003 Verifikasi menu navigasi di Page Header
WebUI.waitForElementVisible(findTestObject('Page_Apotek K-24/ListMenuHeader'), 0)
println("TC-003 Verifikasi menu navigasi di Page Header - Passed")

//TC-005 Verifikasi tautan menu Tentang Kami
WebUI.waitForElementVisible(findTestObject('Page_Apotek K-24/a_Tentang Kami'), 0)
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Tentang Kami'))
urlTentang = WebUI.getUrl()
if(urlTentang=='https://www.apotek-k24.com/tentang-kami') {
	System.out.println("TC-002 Verifikasi elemen Tentang Kami - Passed")
} else {
	System.out.println("TC-002 Verifikasi elemen Tentang Kami - Failed")
}

//TC-006 Verifikasi tautan menu Lokasi Apotek
WebUI.closeBrowser()
WebUI.openBrowser('')
WebUI.navigateToUrl('https://www.apotek-k24.com/home')
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Lokasi Apotek'))
urlLokasi = WebUI.getUrl()
if(urlLokasi=='https://www.apotek-k24.com/location') {
	System.out.println("TC-006 Verifikasi tautan menu Lokasi Apotek - Passed")
} else {
	System.out.println("TC-006 Verifikasi tautan menu Lokasi Apotek - Failed")
}

//TC-007 Verifikasi tautan menu Layanan
WebUI.closeBrowser()
WebUI.openBrowser('')
WebUI.navigateToUrl('https://www.apotek-k24.com/home')
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Layanan'))
WebUI.waitForElementVisible(findTestObject('Page_Apotek K-24/LayananValidasi'), 0)
System.out.println("TC-007 Verifikasi tautan menu Layanan")

//TC-008 Verifikasi tautan menu Karir
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Karir'))
urlKarir = WebUI.getUrl()
if(urlKarir=='https://recruitment.apotek-k24.com/') {
	System.out.println("TC-008 Verifikasi tautan menu Karir - Passed")
} else {
	System.out.println("TC-008 Verifikasi tautan menu Karir - Failed")
}

//TC-009 Verifikasi tautan menu Berita
WebUI.closeBrowser()
WebUI.openBrowser('')
WebUI.navigateToUrl('https://www.apotek-k24.com/home')
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Berita'))
urlBerita = WebUI.getUrl()
if(urlBerita=='https://www.apotek-k24.com/berita') {
	System.out.println("TC-009 Verifikasi tautan menu Berita - Passed")
} else {
	System.out.println("TC-009 Verifikasi tautan menu Berita - Failed")
}

//TC-010 Verifikasi tautan menu Peluang Bisnis
WebUI.closeBrowser()
WebUI.openBrowser('')
WebUI.navigateToUrl('https://www.apotek-k24.com/home')
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/li_Peluang Bisnis'))
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Peluang Bisnis'))
urlPeluang = WebUI.getUrl()
if(urlPeluang=='https://www.apotek-k24.com/peluangbisnis') {
	System.out.println("TC-010 Verifikasi tautan menu Peluang Bisnis - Passed")
} else {
	System.out.println("TC-010 Verifikasi tautan menu Peluang Bisnis - Failed")
}

//TC-011 Verifikasi tautan menu Video Dokter24
WebUI.closeBrowser()
WebUI.openBrowser('')
WebUI.navigateToUrl('https://www.apotek-k24.com/home')
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Video Dokter24'))
urlVideo = WebUI.getUrl()
if(urlVideo=='https://www.youtube.com/c/Dokter24') {
	System.out.println("TC-011 Verifikasi tautan menu Video Dokter24 - Passed")
} else {
	System.out.println("TC-011 Verifikasi tautan menu Video Dokter24 - Failed")
}

//TC-012 Verifikasi tautan menu Majalah
WebUI.closeBrowser()
WebUI.openBrowser('')
WebUI.navigateToUrl('https://www.apotek-k24.com/home')
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Majalah'))
urlMajalah = WebUI.getUrl()
if(urlMajalah=='https://issuu.com/k24inspirasisehat') {
	System.out.println("TC-012 Verifikasi tautan menu Majalah - Passed")
} else {
	System.out.println("TC-012 Verifikasi tautan menu Majalah - Failed")
}

//TC-013 Verifikasi tautan menu CekKlik
WebUI.closeBrowser()
WebUI.openBrowser('')
WebUI.navigateToUrl('https://www.apotek-k24.com/home')
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/img'))
urlCekKlik = WebUI.getUrl()
if(urlCekKlik=='https://cekbpom.pom.go.id/') {
	System.out.println("TC-013 Verifikasi tautan menu CekKlik - Passed")
} else {
	System.out.println("TC-013 Verifikasi tautan menu CekKlik - Failed")
}

//TC-014 Verifikasi fungsi ubah bahasa English
WebUI.closeBrowser()
WebUI.openBrowser('')
WebUI.navigateToUrl('https://www.apotek-k24.com/home')
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_English'))
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
txtEnglish=WebUI.getText(findTestObject('Object Repository/Page_Apotek K-24/ValidasiBahasa'))
if(txtEnglish=='Home  ') {
	System.out.println("Verifikasi fungsi ubah bahasa English - Passed")
} else {
	System.out.println("Verifikasi fungsi ubah bahasa English - Failed")
}

//TC-015 Verifikasi fungsi ubah bahasa Indonesia
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Bahasa Indonesia'))
WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
txtIndo=WebUI.getText(findTestObject('Object Repository/Page_Apotek K-24/ValidasiBahasa'))
if(txtIndo=='Beranda  ') {
	System.out.println("TC-015 Verifikasi fungsi ubah bahasa Indonesia - Passed")
} else {
	System.out.println("TC-015 Verifikasi fungsi ubah bahasa Indonesia - Failed")
}



//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Profil Selengkapnya'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Penghargaan'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/img_1'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/img_1_2'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/img_1_2_3'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Selengkapnya'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Selengkapnya_1'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Selengkapnya_1_2'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Live Chat'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Selengkapnya_1_2_3'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Selengkapnya_1_2_3_4'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Selengkapnya_1_2_3_4_5'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Selengkapnya_1_2_3_4_5_6'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_0811-1624-246'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_customercarek24.co.id'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Selengkapnya_1_2_3_4_5_6_7'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Baca Selengkapnya'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/span_Facebook'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/span_Twitter'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/span_Instagram'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/input_Instagram_subscribe_email'))
//
//WebUI.setText(findTestObject('Object Repository/Page_Apotek K-24/input_Instagram_subscribe_email'), 'asdf')
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/input_Instagram_subscribe_email'))
//
//WebUI.doubleClick(findTestObject('Object Repository/Page_Apotek K-24/input_Instagram_subscribe_email'))
//
//WebUI.setText(findTestObject('Object Repository/Page_Apotek K-24/input_Instagram_subscribe_email'), 'a')
//
//WebUI.doubleClick(findTestObject('Object Repository/Page_Apotek K-24/input_Instagram_subscribe_email'))
//
//WebUI.setText(findTestObject('Object Repository/Page_Apotek K-24/input_Instagram_subscribe_email'), 'sirenvoice48@gmail.com')
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/button_DAFTAR'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Beranda_1'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Tentang Kami_1'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_LOKASI APOTEK K-24 TERDEKAT'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Layanan_1'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Karir_1'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Berita_1'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_PELUANG BISNIS (1)'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Kontak Kami'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Kontak Kami'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/div_PELUANG BISNIS_myModal'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Video Dokter24_1'))
//
//WebUI.click(findTestObject('Object Repository/Page_Apotek K-24/a_Majalah_1'))
//
