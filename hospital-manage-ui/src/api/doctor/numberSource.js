import request from '@/utils/request'

// 添加号源
export function addNumberSource(data) {
  return request({
    url: '/numberSource/numberSource/add',
    method: 'post',
    data: data
  })
}

// 号源列表
export function listNumberSource(doctorId) {
  return request({
    url: '/numberSource/numberSource/list',
    method: 'get',
    params: doctorId
  })
}